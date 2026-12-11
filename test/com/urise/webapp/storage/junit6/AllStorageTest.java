package com.urise.webapp.storage.junit6;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    MapResumeStorageTest.class,
    MapUuidStorageTest.class,
    ListStorageTest.class,
    SortedArrayStorageTest.class,
    ArrayStorageTest.class
})

public class AllStorageTest {
}
