package pt.procurainterna.injection4j;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class ExtendedSet<T> implements Set<T> {

    private final Set<T> set;
    private final Set<T> extension;

    public ExtendedSet(final Set<T> set, final Set<T> extension) {
        this.set = set;
        this.extension = extension;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("Unsupported.");
    }

    @Override
    public boolean isEmpty() {
        return set.isEmpty() || extension.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return set.contains(o) || extension.contains(o);
    }

    @Override
    public Iterator<T> iterator() {
        return new ExtendedIterator<>(set.iterator(), extension.iterator());
    }

    @Override
    public Object[] toArray() {
        final var array = new Object[size()];
        int i = 0;
        for (final T element : this) {
            array[i++] = element;
        }

        return array;
    }

    @Override
    public <E> E[] toArray(E[] a) {
        int size = size(); // Ensure size() is implemented or calculated

        // If the provided array is too small, create a new one of the same runtime type
        if (a.length < size) {
            a = (E[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), size);
        }

        int i = 0;
        Object[] result = a;
        for (T element : this) {
            result[i++] = element;
        }

        // If the array is larger than the set, the spec requires setting the element
        // immediately following the end of the collection to null.
        if (a.length > size) {
            a[size] = null;
        }

        return a;
    }

    @Override
    public boolean add(T e) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (final Object e : c) {
            if (!set.contains(e) && !extension.contains(e)) {
                return false;
            }
        }

        return true;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Unmodifiable");
    }

}
