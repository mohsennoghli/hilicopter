package ir.negahdar.heli.program;

/** A reference file, ready to send back to the browser. */
public record ReferenceFile(String fileName, String contentType, byte[] content) {
}
