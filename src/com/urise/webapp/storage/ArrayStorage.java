package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

/**
 * Array based storage for Resumes
 */
public class ArrayStorage extends AbstractArrayStorage {
    @Override
    protected Object getSearchKey(String uuid) {
        for (int idx = 0; idx < size; idx++) {
            if (storage[idx].getUuid().equals(uuid)) {
                return idx;
            }
        }
        return -1;
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Object key) {
        storage[size++] = resume;
    }

    @Override
    protected void deleteResumeFromStorage(Object key) {
        int index = (Integer) key;
        storage[index] = storage[size - 1];
        storage[size - 1] = null;
        size--;
    }
}
