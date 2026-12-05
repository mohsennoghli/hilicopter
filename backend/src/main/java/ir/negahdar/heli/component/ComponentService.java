package ir.negahdar.heli.component;

/** Component (serialized / life-limited part) lookups for other modules. */
public interface ComponentService {

    Part findPartById(Long id);
}
