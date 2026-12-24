package com.urise.webapp.storage;

import com.urise.webapp.exception.ExistStorageException;
import com.urise.webapp.exception.NotExistStorageException;
import com.urise.webapp.model.Resume;

import java.util.Comparator;
import java.util.List;

public abstract class AbstractStorage<SK> implements Storage {
    private static final Comparator<Resume> STORAGE_COMPARATOR = Comparator.comparing((Resume r) -> r.getFullName()).thenComparing(r -> r.getUuid());

    @Override
    public void update(Resume resume) {
        SK searchKey = getExistingSearchKey(resume.getUuid());
        updateResumeInStorage(resume, searchKey);
    }

    @Override
    public void save(Resume resume) {
        SK searchKey = getNotExistingSearchKey(resume.getUuid());
        saveResumeInStorage(resume, searchKey);
    }

    @Override
    public Resume get(String uuid) {
        SK searchKey = getExistingSearchKey(uuid);
        return getResumeFromStorage(searchKey);
    }

    @Override
    public void delete(String uuid) {
        SK searchKey = getExistingSearchKey(uuid);
        deleteResumeFromStorage(searchKey);
    }

    protected SK getExistingSearchKey(String uuid) {
        SK searchKey = findSearchKey(uuid);

        if (!isExistKey(searchKey)) {
            throw new NotExistStorageException(uuid);
        }

        return searchKey;
    }

    protected SK getNotExistingSearchKey(String uuid) {
        SK searchKey = findSearchKey(uuid);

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

    protected abstract SK findSearchKey(String uuid);

    protected abstract boolean isExistKey(SK searchKey);

    protected abstract void updateResumeInStorage(Resume resume, SK searchKey);

    protected abstract void saveResumeInStorage(Resume resume, SK searchKey);

    protected abstract Resume getResumeFromStorage(SK searchKey);

    protected abstract void deleteResumeFromStorage(SK searchKey);

    protected abstract List<Resume> getStorageList();
}
