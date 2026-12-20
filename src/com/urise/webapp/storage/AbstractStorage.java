package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.model.Resume;

import java.util.Comparator;
import java.util.List;

public abstract class AbstractStorage implements Storage {
    private static final Comparator<Resume> STORAGE_COMPARATOR = Comparator.comparing((Resume r) -> r.getFullName()).thenComparing(r -> r.getUuid());

    @Override
    public void update(Resume resume) {
        Object searchKey = getExistingSearchKey(resume.getUuid());
        updateResumeInStorage(resume, searchKey);
    }

    @Override
    public void save(Resume resume) {
        Object searchKey = getNotExistingSearchKey(resume.getUuid());
        saveResumeInStorage(resume, searchKey);
    }

    @Override
    public Resume get(String uuid) {
        Object searchKey = getExistingSearchKey(uuid);
        return getResumeFromStorage(searchKey);
    }

    @Override
    public void delete(String uuid) {
        Object searchKey = getExistingSearchKey(uuid);
        deleteResumeFromStorage(searchKey);
    }

    protected Object getExistingSearchKey(String uuid) {
        Object searchKey = findSearchKey(uuid);

        if (!isExistKey(searchKey)) {
            throw new NotExistStorageException(uuid);
        }

        return searchKey;
    }

    protected Object getNotExistingSearchKey(String uuid) {
        Object searchKey = findSearchKey(uuid);

        if (isExistKey(searchKey)) {
            throw new ExistStorageException(uuid);
        }

        return searchKey;
    }

    @Override
    public List<Resume> getAllSorted() {
        List<Resume> storageList = getStorageList();
        storageList.sort(STORAGE_COMPARATOR);
        return storageList;
    }

    protected abstract Object findSearchKey(String uuid);

    protected abstract boolean isExistKey(Object searchKey);

    protected abstract void updateResumeInStorage(Resume resume, Object searchKey);

    protected abstract void saveResumeInStorage(Resume resume, Object searchKey);

    protected abstract Resume getResumeFromStorage(Object searchKey);

    protected abstract void deleteResumeFromStorage(Object searchKey);

    protected abstract List<Resume> getStorageList();
}
