package pt.procurainterna.injection4j;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ExtendedList<T> implements List<T> {

    private final List<T> list;
    private final List<T> extension;

    public ExtendedList(final List<T> list, final List<T> extension) {
        this.list = list;
        this.extension = extension;
    }

    @Override
    public int size() {
        return list.size() + extension.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty() && extension.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return list.contains(o) || extension.contains(o);
    }

    @Override
    public Iterator<T> iterator() {
        return new ExtendedIterator<>(list.iterator(), extension.iterator());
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
            if (!list.contains(e) && !extension.contains(e)) {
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

    @Override
    public T get(int index) {
        if (index < list.size()) {
            return list.get(index);
        }

        return extension.get(index - list.size());
    }

    @Override
    public int indexOf(Object o) {
        final int index = list.indexOf(o);
        if (index != -1) {
            return index;
        }

        return extension.indexOf(o) + list.size();
    }

    @Override
    public int lastIndexOf(Object o) {
        final int index = extension.lastIndexOf(o);
        if (index != -1) {
            return index + list.size();
        }

        return list.lastIndexOf(o);
    }

    @Override
    public ListIterator<T> listIterator() {
        return new ExtendedListIterator<>(list.listIterator(), extension.listIterator());
    }

    @Override
    public ListIterator<T> listIterator(int index) {
        throw new UnsupportedOperationException("Unsupported");
    }

    @Override
    public List<T> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("Unsupported");
    }

    @Override
    public boolean addAll(int index, Collection<? extends T> c) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public T set(int index, T element) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public void add(int index, T element) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public T remove(int index) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

}
