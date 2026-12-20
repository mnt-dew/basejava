package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

/**
 * Array based storage for Resumes
 */
public class ArrayStorage extends AbstractArrayStorage {
    @Override
    protected Object findSearchKey(String uuid) {
        for (int idx = 0; idx < size; idx++) {
            if (storage[idx].getUuid().equals(uuid)) {
                return idx;
            }
        }
        return -1;
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Object searchKey) {
        storage[size] = resume;
    }

    @Override
    protected void deleteResumeByIndex(int key) {
        storage[key] = storage[size - 1];
    }
}
