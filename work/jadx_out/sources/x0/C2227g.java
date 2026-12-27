package x0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.google.android.gms.ads.internal.util.p;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import y0.C2248a;

/* renamed from: x0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2227g extends SQLiteOpenHelper implements AutoCloseable {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f25003q = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Context f25004k;

    /* renamed from: l, reason: collision with root package name */
    public final C2224d f25005l;

    /* renamed from: m, reason: collision with root package name */
    public final p f25006m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f25007n;

    /* renamed from: o, reason: collision with root package name */
    public final C2248a f25008o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f25009p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2227g(Context context, String str, final C2224d c2224d, final p pVar) {
        super(context, str, null, pVar.f7056b, new DatabaseErrorHandler() { // from class: x0.e
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                I4.d.e(p.this, "$callback");
                C2224d c2224d2 = c2224d;
                int i6 = C2227g.f25003q;
                I4.d.d(sQLiteDatabase, "dbObj");
                C2223c J2 = com.bumptech.glide.e.J(c2224d2, sQLiteDatabase);
                SQLiteDatabase sQLiteDatabase2 = J2.f24997k;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        p.d(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                I4.d.d(obj, "p.second");
                                p.d((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                p.d(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    J2.close();
                } catch (IOException unused2) {
                }
            }
        });
        String str2;
        I4.d.e(context, "context");
        I4.d.e(pVar, "callback");
        this.f25004k = context;
        this.f25005l = c2224d;
        this.f25006m = pVar;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            I4.d.d(str2, "randomUUID().toString()");
        } else {
            str2 = str;
        }
        this.f25008o = new C2248a(str2, context.getCacheDir(), false);
    }

    public final C2223c a(boolean z5) {
        boolean z6;
        C2248a c2248a = this.f25008o;
        try {
            if (!this.f25009p && getDatabaseName() != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            c2248a.a(z6);
            this.f25007n = false;
            SQLiteDatabase g = g(z5);
            if (this.f25007n) {
                close();
                C2223c a6 = a(z5);
                c2248a.b();
                return a6;
            }
            C2223c J2 = com.bumptech.glide.e.J(this.f25005l, g);
            c2248a.b();
            return J2;
        } catch (Throwable th) {
            c2248a.b();
            throw th;
        }
    }

    public final SQLiteDatabase c(boolean z5) {
        if (z5) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            I4.d.d(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        I4.d.d(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C2248a c2248a = this.f25008o;
        try {
            c2248a.a(c2248a.f25111a);
            super.close();
            this.f25005l.f24998a = null;
            this.f25009p = false;
        } finally {
            c2248a.b();
        }
    }

    public final SQLiteDatabase g(boolean z5) {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z6 = this.f25009p;
        Context context = this.f25004k;
        if (databaseName != null && !z6 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            return c(z5);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return c(z5);
            } catch (Throwable th) {
                super.close();
                if (th instanceof C2226f) {
                    C2226f c2226f = th;
                    int a6 = u.f.a(c2226f.f25001k);
                    Throwable th2 = c2226f.f25002l;
                    if (a6 != 0 && a6 != 1 && a6 != 2 && a6 != 3) {
                        if (th2 instanceof SQLiteException) {
                            context.deleteDatabase(databaseName);
                            try {
                                return c(z5);
                            } catch (C2226f e) {
                                throw e.f25002l;
                            }
                        }
                        throw th2;
                    }
                    throw th2;
                }
                if (th instanceof SQLiteException) {
                    throw th;
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        I4.d.e(sQLiteDatabase, "db");
        boolean z5 = this.f25007n;
        p pVar = this.f25006m;
        if (!z5 && pVar.f7056b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            com.bumptech.glide.e.J(this.f25005l, sQLiteDatabase);
            pVar.getClass();
        } catch (Throwable th) {
            throw new C2226f(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        I4.d.e(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f25006m.o(com.bumptech.glide.e.J(this.f25005l, sQLiteDatabase));
        } catch (Throwable th) {
            throw new C2226f(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        I4.d.e(sQLiteDatabase, "db");
        this.f25007n = true;
        try {
            this.f25006m.q(com.bumptech.glide.e.J(this.f25005l, sQLiteDatabase), i6, i7);
        } catch (Throwable th) {
            throw new C2226f(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        I4.d.e(sQLiteDatabase, "db");
        if (!this.f25007n) {
            try {
                this.f25006m.p(com.bumptech.glide.e.J(this.f25005l, sQLiteDatabase));
            } catch (Throwable th) {
                throw new C2226f(5, th);
            }
        }
        this.f25009p = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        I4.d.e(sQLiteDatabase, "sqLiteDatabase");
        this.f25007n = true;
        try {
            this.f25006m.q(com.bumptech.glide.e.J(this.f25005l, sQLiteDatabase), i6, i7);
        } catch (Throwable th) {
            throw new C2226f(3, th);
        }
    }
}
