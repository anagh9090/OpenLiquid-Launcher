package r0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* renamed from: r0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2079n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f23785a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23786b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f23787c;

    public AbstractC2079n(Context context, String str, int i6, String str2) {
        this.f23786b = str2;
        this.f23787c = new com.luutinhit.weather.g(this, context, str, i6);
        this.f23785a = false;
    }

    public void a(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat((String) this.f23786b));
        g(sQLiteDatabase);
    }

    public void b(String str, String[] strArr) {
        if (!this.f23785a) {
            try {
                ((com.luutinhit.weather.g) this.f23787c).getWritableDatabase().delete((String) this.f23786b, str, strArr);
            } catch (SQLiteFullException unused) {
                this.f23785a = true;
            } catch (SQLiteException unused2) {
            }
        }
    }

    public int c(int i6, int i7) {
        int e = e(i6);
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            int e4 = e(i10);
            i8 += e4;
            if (i8 == i7) {
                i9++;
                i8 = 0;
            } else if (i8 > i7) {
                i9++;
                i8 = e4;
            }
        }
        if (i8 + e > i7) {
            return i9 + 1;
        }
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0051 -> B:18:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0053 -> B:18:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0055 -> B:18:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int d(int i6, int i7) {
        int i8;
        int i9;
        int e = e(i6);
        if (e != i7) {
            if (this.f23785a) {
                SparseIntArray sparseIntArray = (SparseIntArray) this.f23786b;
                int size = sparseIntArray.size() - 1;
                int i10 = 0;
                while (i10 <= size) {
                    int i11 = (i10 + size) >>> 1;
                    if (sparseIntArray.keyAt(i11) < i6) {
                        i10 = i11 + 1;
                    } else {
                        size = i11 - 1;
                    }
                }
                int i12 = i10 - 1;
                if (i12 >= 0 && i12 < sparseIntArray.size()) {
                    i8 = sparseIntArray.keyAt(i12);
                } else {
                    i8 = -1;
                }
                if (i8 >= 0) {
                    i9 = e(i8) + sparseIntArray.get(i8);
                    i8++;
                    if (i8 >= i6) {
                        int e4 = e(i8);
                        i9 += e4;
                        if (i9 == i7) {
                            i9 = 0;
                        } else if (i9 > i7) {
                            i9 = e4;
                        }
                        i8++;
                        if (i8 >= i6) {
                            if (e + i9 <= i7) {
                                return i9;
                            }
                        }
                    }
                }
            }
            i8 = 0;
            i9 = 0;
            if (i8 >= i6) {
            }
        }
        return 0;
    }

    public abstract int e(int i6);

    public void f() {
        ((SparseIntArray) this.f23786b).clear();
    }

    public abstract void g(SQLiteDatabase sQLiteDatabase);

    public Cursor i(String str, String[] strArr, String[] strArr2) {
        return ((com.luutinhit.weather.g) this.f23787c).getReadableDatabase().query((String) this.f23786b, strArr, str, strArr2, null, null, null);
    }

    public int j(ContentValues contentValues, String str, String[] strArr) {
        if (!this.f23785a) {
            try {
                return ((com.luutinhit.weather.g) this.f23787c).getWritableDatabase().update((String) this.f23786b, contentValues, str, strArr);
            } catch (SQLiteFullException unused) {
                this.f23785a = true;
                return 0;
            } catch (SQLiteException unused2) {
                return 0;
            }
        }
        return 0;
    }

    public void k(ContentValues contentValues, ContentValues contentValues2, String[] strArr) {
        if (!this.f23785a) {
            try {
                m(((com.luutinhit.weather.g) this.f23787c).getWritableDatabase(), contentValues, contentValues2, strArr);
            } catch (SQLiteFullException unused) {
                this.f23785a = true;
            } catch (SQLiteException unused2) {
            }
        }
    }

    public void l(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        ContentValues contentValues;
        if (!this.f23785a && !arrayList.isEmpty() && arrayList.size() == arrayList3.size()) {
            SQLiteDatabase writableDatabase = ((com.luutinhit.weather.g) this.f23787c).getWritableDatabase();
            try {
                try {
                    try {
                        writableDatabase.beginTransaction();
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            ContentValues contentValues2 = (ContentValues) arrayList.get(i6);
                            if (contentValues2 != null) {
                                if (i6 < arrayList2.size()) {
                                    contentValues = (ContentValues) arrayList2.get(i6);
                                } else {
                                    contentValues = null;
                                }
                                m(writableDatabase, contentValues2, contentValues, (String[]) arrayList3.get(i6));
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        if (writableDatabase.inTransaction()) {
                            writableDatabase.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                } catch (SQLiteFullException unused2) {
                    this.f23785a = true;
                    if (!writableDatabase.inTransaction()) {
                        return;
                    }
                    writableDatabase.endTransaction();
                } catch (SQLiteException unused3) {
                    if (!writableDatabase.inTransaction()) {
                        return;
                    }
                    writableDatabase.endTransaction();
                }
            } catch (Throwable th) {
                try {
                    if (writableDatabase.inTransaction()) {
                        writableDatabase.endTransaction();
                    }
                } catch (Throwable unused4) {
                }
                throw th;
            }
        }
    }

    public void m(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, ContentValues contentValues2, String[] strArr) {
        ContentValues contentValues3;
        String str = (String) this.f23786b;
        if (sQLiteDatabase.update(str, contentValues, "componentName = ? AND profileId = ?", strArr) <= 0) {
            if (contentValues2 != null && contentValues2.size() > 0) {
                contentValues3 = new ContentValues(contentValues2);
                contentValues3.putAll(contentValues);
            } else {
                contentValues3 = contentValues;
            }
            if (sQLiteDatabase.insertWithOnConflict(str, null, contentValues3, 4) == -1) {
                sQLiteDatabase.update(str, contentValues, "componentName = ? AND profileId = ?", strArr);
            }
        }
    }

    public AbstractC2079n() {
        this.f23786b = new SparseIntArray();
        this.f23787c = new SparseIntArray();
        this.f23785a = false;
    }

    public void h(SQLiteDatabase sQLiteDatabase) {
    }
}
