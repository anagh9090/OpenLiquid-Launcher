package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: com.luutinhit.launcher6.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1586j {
    long generateNewItemId();

    long insertAndCheck(SQLiteDatabase sQLiteDatabase, ContentValues contentValues);
}
