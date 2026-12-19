#!/usr/bin/env python3
import io, json, sys, urllib.request, urllib.error, uuid
from openpyxl import Workbook

BASE = sys.argv[1] if len(sys.argv) > 1 else 'http://127.0.0.1:18080'
opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))
results = []

def call(name, method, path, body=None, expected=(200,201,204), raw=None, content_type='application/json'):
    data = raw
    headers = {}
    if body is not None:
        data = json.dumps(body).encode()
        headers['Content-Type'] = content_type
    elif raw is not None:
        headers['Content-Type'] = content_type
    req = urllib.request.Request(BASE + path, data=data, headers=headers, method=method)
    try:
        with opener.open(req, timeout=30) as r:
            payload = r.read()
            status = r.status
    except urllib.error.HTTPError as e:
        payload = e.read(); status = e.code
    except Exception as e:
        results.append({'name':name,'method':method,'path':path,'status':None,'ok':False,'error':str(e)})
        print(f'FAIL {name}: {e}')
        return None
    try:
        parsed = json.loads(payload) if payload else None
    except Exception:
        parsed = payload[:500].decode('utf-8','replace')
    ok = status in expected
    results.append({'name':name,'method':method,'path':path,'status':status,'ok':ok,
                    'response': parsed if not ok else (parsed if isinstance(parsed,dict) else f'{type(parsed).__name__} len={len(parsed) if hasattr(parsed,"__len__") else "?"}')})
    print(f'{"PASS" if ok else "FAIL"} {name}: {method} {path} -> {status}')
    if not ok:
        print(' ', str(parsed)[:1000])
    return parsed if ok else None

def multipart(name, path, filename, content, ctype):
    boundary = '----heli' + uuid.uuid4().hex
    raw = (f'--{boundary}\r\nContent-Disposition: form-data; name="file"; filename="{filename}"\r\n'
           f'Content-Type: {ctype}\r\n\r\n').encode() + content + f'\r\n--{boundary}--\r\n'.encode()
    return call(name,'POST',path,raw=raw,content_type=f'multipart/form-data; boundary={boundary}')

# Read-only form/list endpoints
for name,path in [
 ('Unit items list','/api/unit-items'),('Defects list','/api/defects'),
 ('Recurring defects -14','/api/defects/recurring'),('Most serious defects','/api/defects/most-serious?assetId=1'),
 ('Deferred faults','/api/defects/deferred-faults?assetId=1'),('Work orders list','/api/work-orders'),
 ('Activity cards list','/api/activity-cards'),('Programs -16 list','/api/programs'),
 ('Inspections -18 list','/api/inspections'),('Inspection items list','/api/inspection-items'),
 ('Inspection templates list','/api/inspection-templates'),('Modifications -5 list','/api/modifications'),
 ('Flight records -12 list','/api/flight-records?assetId=1'),('Parts list','/api/parts?assetId=1'),
 ('Engines list','/api/engines?assetId=1'),('Cannibalizations list','/api/cannibalizations'),
 ('Carry forwards list','/api/carry-forwards'),('Directives AD/SB list','/api/directives'),
 ('Test records list','/api/test-records'),('Life extensions list','/api/life-extensions'),
 ('References list','/api/references'),('Standard failures list','/api/standard-failures'),
 ('Exploded view figures list','/api/exploded-view-figures'),('Form helps list','/api/form-helps'),
 ('Reports summary','/api/reports/summary'),('Form 13 list','/api/form-13?assetId=1'),
 ('Unit item detail','/api/unit-items/1'),('Logbook','/api/unit-items/1/logbook'),
 ('Historical view','/api/unit-items/1/history'),('Unit item search','/api/unit-items/search?q=HELI-001'),
]: call(name,'GET',path)

suffix = uuid.uuid4().hex[:8].upper()
asset = call('Create unit item','POST','/api/unit-items',{
 'code':f'TEST-{suffix}','name':'API Smoke Test Helicopter','type':'Bell 214A',
 'serialNumber':f'SN-{suffix}','registration':'TEST','status':'AIRWORTHY',
 'totalHours':100,'totalCycles':50,'nextMaintenanceDue':'2027-12-31'})
asset_id = asset['id'] if asset else 1

wb=Workbook(); ws=wb.active
ws.append(['code','name','type','serial','registration','status','totalHours','totalCycles','nextMaintenanceDue'])
ws.append([f'XLS-{suffix}','Excel Import Test','Bell 212',f'XSN-{suffix}','XLS','AIRWORTHY',200,80,'2027-11-30'])
buf=io.BytesIO(); wb.save(buf)
multipart('Excel unit-item import','/api/unit-items/import','test.xlsx',buf.getvalue(),
          'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet')

card = call('Create activity card','POST','/api/activity-cards',{
 'taskNumber':f'TASK-{suffix}','ataChapter':'62','title':'API smoke inspection',
 'description':'Created by API smoke test','reference':'TEST-REF','estManHours':2.5,
 'source':'AMP','aircraftType':'Bell 214A','createdDate':'2026-12-14'})
card_id = card['id'] if card else 1
call('Update activity card','PUT',f'/api/activity-cards/{card_id}',{
 'taskNumber':f'TASK-{suffix}','ataChapter':'62','title':'API smoke inspection updated',
 'description':'Updated','reference':'TEST-REF-2','estManHours':3,'source':'AMP','aircraftType':'Bell 214A','createdDate':'2026-12-14'})

program = call('Create program -16','POST','/api/programs',{
 'assetId':asset_id,'activityCardId':card_id,'title':'API smoke program','intervalHours':25,
 'intervalDays':14,'lastDoneHours':100,'lastDoneDate':'2026-12-14','nextDueHours':125,'nextDueDate':'2026-12-28'})
program_id = program['id'] if program else None
if program_id:
    call('Suspend program','PATCH',f'/api/programs/{program_id}/status',{'status':'SUSPENDED'})
    call('Reactivate program','PATCH',f'/api/programs/{program_id}/status',{'status':'ACTIVE'})

ref18 = call('Create inspection reference','POST','/api/references',{'referenceCode':f'REF18-{suffix}','fileName':'inspection.pdf','fileSummary':'Inspection reference'})
ref18_code = f'REF18-{suffix}'
item = call('Create inspection item','POST','/api/inspection-items',{
 'description':f'API smoke inspection item {suffix}','referenceCode':ref18_code,'frequencyHours':25,'frequencyDays':14})
item_id = item['id'] if item else 1
call('Update inspection item','PUT',f'/api/inspection-items/{item_id}',{
 'description':f'API smoke inspection item {suffix} updated','referenceCode':ref18_code,'frequencyHours':50,'frequencyDays':30})
template = call('Create inspection template','POST','/api/inspection-templates',{
 'helicopterModel':'Bell 214A','inspectionItemId':item_id,'referenceCode':ref18_code,'frequencyHours':25,'frequencyDays':14})
template_id = template['id'] if template else None
if template_id:
    call('Update inspection template','PUT',f'/api/inspection-templates/{template_id}',{
     'helicopterModel':'Bell 214A','inspectionItemId':item_id,'referenceCode':ref18_code,'frequencyHours':50,'frequencyDays':30})
    call('Apply inspection template','POST',f'/api/inspection-templates/{template_id}/apply?assetId={asset_id}')

inspection = call('Create inspection -18','POST','/api/inspections',{
 'assetId':asset_id,'title':'API smoke inspection','description':'Created by test','intervalHours':25,
 'intervalDays':14,'lastDoneDate':'2026-12-14','nextDueDate':'2026-12-28','nextDueHours':125,
 'referenceCode':ref18_code,'itemInspectionId':item_id,'status':'ACTIVE','visitType':'OTHER'})
inspection_id = inspection['id'] if inspection else None
if inspection_id:
    call('Update inspection -18','PUT',f'/api/inspections/{inspection_id}',{
     'referenceCode':ref18_code,'intervalHours':50,'intervalDays':30,'lastDoneDate':'2026-12-14',
     'nextDueDate':'2027-01-13','nextDueHours':150,'visitType':'OTHER'})
    call('Complete inspection -18','POST',f'/api/inspections/{inspection_id}/complete',
         {'actualHours':100,'actualDate':'2026-12-14'})

reference = call('Create reference','POST','/api/references',{
 'referenceCode':f'REF-{suffix}','fileName':'test.txt','fileSummary':'API smoke reference'})
ref_id = reference['id'] if reference else None
if ref_id:
    call('Update reference','PUT',f'/api/references/{ref_id}',{
     'referenceCode':f'REF-{suffix}','fileName':'test.txt','fileSummary':'Updated summary'})
    multipart('Upload reference file',f'/api/references/{ref_id}/file','test.pdf',b'%PDF-1.4\n1 0 obj<<>>endobj\ntrailer<<>>\n%%EOF','application/pdf')
    call('Download reference file','GET',f'/api/references/{ref_id}/file')
    call('Delete reference','DELETE',f'/api/references/{ref_id}')

directive = call('Create directive AD/SB','POST','/api/directives',{
 'assetId':asset_id,'referenceNumber':f'AD-{suffix}','title':'API smoke directive','type':'AD',
 'applicability':'Bell 214A','dueDate':'2027-01-31','status':'APPLICABLE'})
if directive:
    call('Update directive AD/SB','PUT',f"/api/directives/{directive['id']}",{
     'assetId':asset_id,'referenceNumber':f'AD-{suffix}','title':'API smoke directive updated','type':'SB',
     'applicability':'Bell 214A','dueDate':'2027-02-28','status':'PENDING'})

wo = call('Create work order','POST','/api/work-orders',{
 'woNumber':f'WO-{suffix}','assetId':asset_id,'type':'UNSCHEDULED','priority':'ROUTINE',
 'status':'DRAFT','source':'OTHER','station':'Test Station','estHours':4,'shop':None})
wo_id = wo['id'] if wo else 1
call('Work order detail','GET',f'/api/work-orders/{wo_id}/detail')
line = call('Create work-order task line','POST',f'/api/work-orders/{wo_id}/task-lines',{
 'activityCardId':card_id,'sequence':1,'taskNumber':f'TASK-{suffix}','ataChapter':'62',
 'description':'Smoke task','reference':'TEST-REF','estManHours':2,'status':'PENDING'})
# task-lines endpoint may return detail or line; discover line id from detail
detail = call('Read work-order detail after task line','GET',f'/api/work-orders/{wo_id}/detail')
line_id = None
if isinstance(detail,dict):
    lines = detail.get('taskLines') or detail.get('lines') or []
    if lines: line_id = lines[-1].get('id')
if isinstance(line,dict) and line.get('id'): line_id = line['id']
if line_id:
    call('Update work-order task line','PATCH',f'/api/work-orders/{wo_id}/task-lines/{line_id}',
         {'status':'IN_PROGRESS','estManHours':2.5})
    call('Delete work-order task line','DELETE',f'/api/work-orders/{wo_id}/task-lines/{line_id}')
call('Send work order to shop','POST',f'/api/work-orders/{wo_id}/send-to-shop',{'shop':'Test Shop'})
call('Update work-order status','PATCH',f'/api/work-orders/{wo_id}',{'status':'IN_PROGRESS','crsBy':None})

def defect(title):
    return call(f'Create defect {title}','POST','/api/defects',{
     'assetId':asset_id,'title':title,'description':'API smoke defect','ataChapter':'62',
     'statusSymbol':'DIAGONAL','status':'OPEN','reportedBy':'API Test','flightHoursAtReport':100,
     'flightCyclesAtReport':50,'reportedDate':'2026-12-14','grounding':False})

d1 = defect(f'API smoke defect {suffix}')
if d1:
    did=d1['id']
    call('Defect detail','GET',f'/api/defects/{did}')
    call('Add related action','POST',f'/api/defects/{did}/related-actions',{
     'lineNo':1,'staSymbol':'DIAGONAL','relatedActionText':'Inspect component','actionText':'Inspection started',
     'performerPid':'TESTER','category':'F','mmh':1,'staInitialled':True,'satisfactory':False})
    call('Read related actions','GET',f'/api/defects/{did}/related-actions')
    call('Add TI finding','POST',f'/api/defects/{did}/ti-findings',{
     'organization':'Test Org','typeInspection':'Visual','findings':'No crack found','tiPid':'TI-1',
     'tiManHours':0.5,'inspOk':True})
    call('Read TI findings','GET',f'/api/defects/{did}/ti-findings')
    call('Assign TI symbol','PATCH',f'/api/defects/{did}/symbol',
         {'symbol':'CIRCLED_X','tiPid':'TI-1','date':'2026-12-14'})
    call('Create WO from defect','POST',f'/api/defects/{did}/create-work-order',{})
    call('Correct defect','POST',f'/api/defects/{did}/correct',{
     'actionCode':'C','actionText':'Repaired','correctedBy':'TESTER','category':'F','manHours':2,
     'correctedDate':'2026-12-14','tiPid':'TI-1','tiManHours':0.5,'inspOk':True})

d2 = defect(f'API defer defect {suffix}')
if d2:
    call('Defer defect','POST',f"/api/defects/{d2['id']}/defer",{
     'reasonForDelay':'Awaiting part','authorisedBy':'SUPERVISOR','reEnterByDate':'2026-12-21',
     'transferredBy':'TESTER','reasonType':'FAULT'})
    call('Read defect deferrals','GET',f"/api/defects/{d2['id']}/deferrals")
    deferred = call('Read deferred faults after defer','GET','/api/defects/deferred-faults?assetId='+str(asset_id))
    if isinstance(deferred,list):
        match=[x for x in deferred if x.get('defectId')==d2['id'] or x.get('id')==d2['id']]
        if match:
            df_id=match[-1].get('deferredFaultId') or match[-1].get('id')
            call('Re-enter deferred fault','POST',f'/api/defects/deferred-faults/{df_id}/re-enter',{})

d3 = defect(f'API carry-forward defect {suffix}')
if d3:
    call('Carry forward defect','POST',f"/api/defects/{d3['id']}/carry-forward",
         {'reason':'Carry to next period','carriedFromDate':'2026-12-14'})

asset13 = call('Create fresh asset for form -13','POST','/api/unit-items',{'code':f'F13-{suffix}','name':'Form 13 Test','type':'Bell 212','serialNumber':f'F13SN-{suffix}','status':'AIRWORTHY','totalHours':10,'totalCycles':5})
asset13_id = asset13['id'] if asset13 else asset_id
form13 = call('Create form -13 record','POST','/api/form-13',{'assetId':asset13_id,'remarks':'API smoke'})
if form13:
    fid=form13['id']
    call('Read form -13 record','GET',f'/api/form-13/{fid}')
    added_list = call('Add defect to form -13','POST',f'/api/form-13/{fid}/defects',[{
     'assetId':asset13_id,'title':f'Form13 defect {suffix}','description':'Added through form 13',
     'ataChapter':'62','statusSymbol':'DIAGONAL','status':'OPEN','reportedBy':'API Test',
     'reportedDate':'2026-12-14','grounding':False}])
    added = added_list[0] if isinstance(added_list,list) and added_list else None
    if added:
        call('Correct form -13 defect','POST',f"/api/defects/{added['id']}/correct",{
         'actionCode':'B','actionText':'Adjusted','correctedBy':'TESTER','category':'F','manHours':1,
         'correctedDate':'2026-12-14','inspOk':True})
    call('Close form -13 record','POST',f'/api/form-13/{fid}/close',{})

flight = call('Create flight record -12','POST','/api/flight-records',{
 'assetId':asset_id,'flightDate':'2026-12-14','organization':'Test Org','station':'Test Station',
 'flightHours':1,'flightMinutes':30,'landings':2,'autoRotations':0,'hotStarts':0,
 'crew':[{'role':'PILOT','name':'Test Pilot'},{'role':'CREW_CHIEF','name':'Test Chief'}]})
if flight:
    fid=flight['id']
    call('Read flight record','GET',f'/api/flight-records/{fid}')
    call('Update flight record','PUT',f'/api/flight-records/{fid}',{
     'flightDate':'2026-12-14','organization':'Test Org','station':'Test Station','flightHours':1,
     'flightMinutes':36,'landings':3,'autoRotations':1,'hotStarts':0,
     'crew':[{'role':'PILOT','name':'Test Pilot'},{'role':'CREW_CHIEF','name':'Test Chief'}]})
    call('End day flight record','POST',f'/api/flight-records/{fid}/end-day',{})

# Part under an existing assembly of HELI-001, then life extension + cannibalization to HELI-002
detail1 = call('Read donor asset assemblies','GET','/api/unit-items/1')
assembly_id = detail1['assemblies'][0]['children'][0]['id'] if detail1 else 1
part = call('Create serialized part','POST','/api/parts',{
 'assemblyId':assembly_id,'partNumber':f'PN-{suffix}','serialNumber':f'PSN-{suffix}',
 'nomenclature':'API smoke part','manufacturer':'Test Manufacturer','status':'INSTALLED',
 'tsnHours':100,'csnCycles':50,'tsoHours':10,'lifeLimitHours':1000,'lifeLimitCycles':500,
 'lifeLimitDate':'2030-12-31','releaseCertNumber':'CERT-TEST','installedDate':'2026-12-14'})
part_id = part['id'] if part else 1

life = call('Create life extension','POST','/api/life-extensions',{
 'partId':part_id,'newLimitHours':1200,'newLimitCycles':600,'newLimitDate':'2031-12-31',
 'reason':'API smoke','basis':'ENGINEERING_ORDER','authority':'Test Authority','authorityReference':'AUTH-TEST',
 'approvedBy':'Approver','approvedDate':'2026-12-14','effectiveDate':'2026-12-14','status':'REQUESTED'})
if life:
    call('Read life extension','GET',f"/api/life-extensions/{life['id']}")
    call('Approve life extension','PATCH',f"/api/life-extensions/{life['id']}",{'status':'APPROVED'})

cann = call('Create cannibalization','POST','/api/cannibalizations',{
 'donorAssetId':1,'receivingAssetId':2,'partId':part_id,'cannibalizationNumber':f'CANN-{suffix}',
 'reason':'API smoke','authorizationBy':'SUPERVISOR','authorizedDate':'2026-12-14','status':'REQUESTED'})
if cann:
    for st in ['AUTHORIZED','REMOVED','INSTALLED','COMPLETED']:
        call(f'Cannibalization {st}','PATCH',f"/api/cannibalizations/{cann['id']}/status",{'status':st})

testrec = call('Create test record','POST','/api/test-records',{
 'workOrderId':wo_id,'defectId':d1['id'] if d1 else None,'testType':'OPERATIONAL_CHECK',
 'performedBy':'TESTER','testedBy':'TESTER','inspector':'TI-1','result':'PASS',
 'remarks':'API smoke','testDate':'2026-12-14'})
if testrec:
    call('Read test record','GET',f"/api/test-records/{testrec['id']}")

helps = call('Read form helps for update test','GET','/api/form-helps')
if isinstance(helps,list) and helps:
    h=helps[0]; code=h.get('formCode') or h.get('code')
    if code:
        call('Read one form help','GET',f'/api/form-helps/{code}')
        call('Update form help','PUT',f'/api/form-helps/{code}',{
         'title':h.get('title'),'body':(h.get('body') or '')+'\n[API smoke test]','updatedBy':'API Test'})
        call('Restore form help','PUT',f'/api/form-helps/{code}',{
         'title':h.get('title'),'body':h.get('body'),'updatedBy':h.get('updatedBy')})

call('Run due transfer','POST',f'/api/due-transfer/run?assetId={asset_id}')
call('Reports summary after tests','GET','/api/reports/summary')

passed=sum(1 for r in results if r['ok']); failed=len(results)-passed
summary={'base':BASE,'total':len(results),'passed':passed,'failed':failed,'results':results}
with open('/tmp/heli-api-smoke-results.json','w',encoding='utf-8') as f:
    json.dump(summary,f,ensure_ascii=False,indent=2)
print(f'\nTOTAL {len(results)} PASS {passed} FAIL {failed}')
for r in results:
    if not r['ok']: print('FAILED:',r['name'],r['status'],str(r.get('response') or r.get('error'))[:500])
sys.exit(1 if failed else 0)
