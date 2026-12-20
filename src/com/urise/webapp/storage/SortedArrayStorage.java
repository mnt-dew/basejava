package com.urise.webapp.storage;

import com.urise.webapp.model.Resume;

import java.util.Arrays;
import java.util.Comparator;

public class SortedArrayStorage extends AbstractArrayStorage {
    private static final Comparator<Resume> RESUME_COMPARATOR = (o1, o2) -> o1.getUuid().compareTo(o2.getUuid());

    @Override
    protected Object findSearchKey(String uuid) {
        Resume searchKey = new Resume(uuid, "Search Resume");
        return Arrays.binarySearch(storage, 0, size, searchKey, RESUME_COMPARATOR);
    }

    @Override
    protected void saveResumeInStorage(Resume resume, Object key) {
        int index = (Integer) key;
        int insertIndex = -(index) - 1;
        System.arraycopy(storage, insertIndex, storage, insertIndex + 1, size - insertIndex);
        storage[insertIndex] = resume;
    }

    @Override
    protected void deleteResumeByKey(Object key) {
        System.arraycopy(storage, (Integer) key + 1, storage, (Integer) key, size - ((Integer) key + 1));
    }
}
