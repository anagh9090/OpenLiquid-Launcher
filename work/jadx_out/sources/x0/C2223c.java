package x0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import w0.InterfaceC2177d;

/* renamed from: x0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2223c implements AutoCloseable, Closeable {

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f24996l = new String[0];

    /* renamed from: k, reason: collision with root package name */
    public final SQLiteDatabase f24997k;

    public C2223c(SQLiteDatabase sQLiteDatabase) {
        this.f24997k = sQLiteDatabase;
    }

    public final Cursor A(String str) {
        I4.d.e(str, "query");
        return B(new E1.g(str));
    }

    public final Cursor B(InterfaceC2177d interfaceC2177d) {
        final C2222b c2222b = new C2222b(interfaceC2177d);
        Cursor rawQueryWithFactory = this.f24997k.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: x0.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                C2222b c2222b2 = C2222b.this;
                I4.d.b(sQLiteQuery);
                c2222b2.f24995l.a(new C2229i(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC2177d.c(), f24996l, null);
        I4.d.d(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    public final void C() {
        this.f24997k.setTransactionSuccessful();
    }

    public final void a() {
        this.f24997k.beginTransaction();
    }

    public final void c() {
        this.f24997k.beginTransactionNonExclusive();
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
        this.f24997k.close();
    }

    public final C2230j g(String str) {
        I4.d.e(str, "sql");
        SQLiteStatement compileStatement = this.f24997k.compileStatement(str);
        I4.d.d(compileStatement, "delegate.compileStatement(sql)");
        return new C2230j(compileStatement);
    }

    public final void j() {
        this.f24997k.endTransaction();
    }

    public final void l(String str) {
        I4.d.e(str, "sql");
        this.f24997k.execSQL(str);
    }

    public final void p(Object[] objArr) {
        I4.d.e(objArr, "bindArgs");
        this.f24997k.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final boolean y() {
        return this.f24997k.inTransaction();
    }

    public final boolean z() {
        SQLiteDatabase sQLiteDatabase = this.f24997k;
        I4.d.e(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }
}
