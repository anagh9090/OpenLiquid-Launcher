package com.luutinhit.launcher6;

import android.database.sqlite.SQLiteDatabase;
import java.util.Objects;
import r0.AbstractC2079n;

/* loaded from: classes.dex */
public final class h3 extends AbstractC2079n {
    @Override // r0.AbstractC2079n
    public final void g(SQLiteDatabase sQLiteDatabase) {
        Objects.toString(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS shortcut_and_widget_previews (componentName TEXT NOT NULL, profileId INTEGER NOT NULL, size TEXT NOT NULL, packageName TEXT NOT NULL, lastUpdated INTEGER NOT NULL DEFAULT 0, version INTEGER NOT NULL DEFAULT 0, preview_bitmap BLOB, PRIMARY KEY (componentName, profileId, size) );");
    }
}
