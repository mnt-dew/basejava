package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

/**
 * Array based storage for Resumes
 */
public class ArrayStorage extends AbstractArrayStorage {
    @Override
    protected Integer findSearchKey(String uuid) {
        for (int key = 0; key < size; key++) {
            if (storage[key].getUuid().equals(uuid)) {
                return key;
            }
        }
        return -1;
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Integer searchKey) {
        storage[size] = resume;
    }

    @Override
    protected void deleteResumeByKey(Integer key) {
        storage[key] = storage[size - 1];
    }
}
