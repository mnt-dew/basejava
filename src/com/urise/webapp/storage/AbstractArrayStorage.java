package com.urise.webapp.storage;

import com.urise.webapp.exception.StorageException;
import com.urise.webapp.model.Resume;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public abstract class AbstractArrayStorage extends AbstractStorage {
    public static final int STORAGE_LIMIT = 10000;
    protected final Resume[] storage = new Resume[STORAGE_LIMIT];
    protected int size = 0;

    private static final Comparator<Resume> STORAGE_COMPARATOR = (o1, o2) -> {
        if (Objects.equals(o1.getFullName(), o2.getFullName())) {
            return o1.getUuid().compareTo(o2.getUuid());
        }
        return o1.getFullName().compareTo(o2.getFullName());
    };

    @Override
    public void clear() {
        Arrays.fill(storage, 0, size, null);
        size = 0;
    }

    @Override
    public void save(Resume resume) {
        if (size == STORAGE_LIMIT) {
            throw new StorageException("Хранилище переполнено!", resume.getUuid());
        }
        super.save(resume);
        size++;
    }

    @Override
    public List<Resume> getAllSorted() {
        List<Resume> storageList = Arrays.asList(Arrays.copyOf(storage, size));
        if(!storageList.isEmpty()) {
            storageList.sort(STORAGE_COMPARATOR);
        }
        return storageList;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    protected boolean isExistKey(Object searchKey) {
        return (Integer) searchKey >= 0;
    }

    @Override
    protected void updateResumeInStorage(Resume resume, Object key) {
        int index = (Integer) key;
        storage[index] = resume;
    }

    @Override
    protected Resume getResumeFromStorage(Object key) {
        int index = (Integer) key;
        return storage[index];
    }

    @Override
    protected void deleteResumeFromStorage(Object key) {
        int index = (Integer) key;
        deleteResumeByIndex(storage, index);
        storage[size - 1] = null;
        size--;
    }

    abstract protected void deleteResumeByIndex(Resume[] storage, int index);
}
