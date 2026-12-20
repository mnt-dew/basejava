package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

/**
 * Array based storage for Resumes
 */
public class ArrayStorage extends AbstractArrayStorage {
    @Override
    protected Object findSearchKey(String uuid) {
        for (int key = 0; key < size; key++) {
            if (storage[key].getUuid().equals(uuid)) {
                return key;
            }
        }
        return -1;
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Object searchKey) {
        storage[size] = resume;
    }

    @Override
    protected void deleteResumeByKey(Object key) {
        storage[(Integer) key] = storage[size - 1];
    }
}
