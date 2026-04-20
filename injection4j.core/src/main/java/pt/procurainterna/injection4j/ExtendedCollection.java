package pt.procurainterna.injection4j;

import java.util.Collection;
import java.util.Iterator;

public class ExtendedCollection<T> implements Collection<T> {

    private final Collection<T> collection;
    private final Collection<T> extension;

    public ExtendedCollection(final Collection<T> collection, final Collection<T> extension) {
        this.collection = collection;
        this.extension = extension;
    }

    @Override
    public int size() {
        return collection.size() + extension.size();
    }

    @Override
    public boolean isEmpty() {
        return collection.isEmpty() && extension.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return collection.contains(o) || extension.contains(o);
    }

    @Override
    public Iterator<T> iterator() {
        return new ExtendedIterator<>(collection.iterator(), extension.iterator());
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
    public <T> T[] toArray(T[] a) {
        throw new UnsupportedOperationException("Unimplemented method 'toArray'");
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
            if (!collection.contains(e) && !extension.contains(e)) {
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
