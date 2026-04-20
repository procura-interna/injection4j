package pt.procurainterna.injection4j;

import java.util.ListIterator;

public class ExtendedListIterator<T> implements ListIterator<T> {

    private final ListIterator<T> listIterator;
    private final ListIterator<T> extensionIterator;

    public ExtendedListIterator(final ListIterator<T> listIterator,
            final ListIterator<T> extensionIterator) {
        this.listIterator = listIterator;
        this.extensionIterator = extensionIterator;
    }

    @Override
    public boolean hasNext() {
        return listIterator.hasNext() || extensionIterator.hasNext();
    }

    @Override
    public T next() {
        if (listIterator.hasNext()) {
            return listIterator.next();
        }

        return extensionIterator.next();
    }

    @Override
    public boolean hasPrevious() {
        return listIterator.hasPrevious() || extensionIterator.hasPrevious();
    }

    @Override
    public T previous() {
        if (extensionIterator.hasPrevious()) {
            return extensionIterator.previous();
        }

        return listIterator.previous();
    }

    @Override
    public int nextIndex() {
        if (listIterator.hasNext()) {
            return listIterator.nextIndex();
        }

        return extensionIterator.nextIndex() + listIterator.nextIndex();
    }

    @Override
    public int previousIndex() {
        if (extensionIterator.hasPrevious()) {
            return extensionIterator.previousIndex() + listIterator.nextIndex();
        }

        return listIterator.previousIndex();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public void set(T e) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public void add(T e) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

}
