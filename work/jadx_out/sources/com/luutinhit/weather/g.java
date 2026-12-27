package com.luutinhit.weather;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import r0.AbstractC2079n;

/* loaded from: classes.dex */
public final class g extends SQLiteOpenHelper {

    /* renamed from: m, reason: collision with root package name */
    public static g f20878m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20879k = 0;

    /* renamed from: l, reason: collision with root package name */
    public Object f20880l;

    public /* synthetic */ g(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i6) {
        super(context, str, cursorFactory, i6);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.f20879k) {
            case 0:
                sQLiteDatabase.execSQL((String) this.f20880l);
                return;
            default:
                ((AbstractC2079n) this.f20880l).g(sQLiteDatabase);
                return;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        switch (this.f20879k) {
            case 1:
                if (i6 != i7) {
                    ((AbstractC2079n) this.f20880l).a(sQLiteDatabase, i6, i7);
                    return;
                }
                return;
            default:
                super.onDowngrade(sQLiteDatabase, i6, i7);
                return;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        switch (this.f20879k) {
            case 1:
                super.onOpen(sQLiteDatabase);
                ((AbstractC2079n) this.f20880l).h(sQLiteDatabase);
                return;
            default:
                super.onOpen(sQLiteDatabase);
                return;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        switch (this.f20879k) {
            case 0:
                return;
            default:
                if (i6 != i7) {
                    ((AbstractC2079n) this.f20880l).a(sQLiteDatabase, i6, i7);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AbstractC2079n abstractC2079n, Context context, String str, int i6) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i6);
        this.f20880l = abstractC2079n;
    }

    private final void a(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
    }
}
