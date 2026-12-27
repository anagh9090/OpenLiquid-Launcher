package x0;

import android.database.sqlite.SQLiteStatement;
import w0.InterfaceC2176c;

/* renamed from: x0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2230j extends C2229i implements InterfaceC2176c {

    /* renamed from: l, reason: collision with root package name */
    public final SQLiteStatement f25017l;

    public C2230j(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f25017l = sQLiteStatement;
    }

    public final long a() {
        return this.f25017l.executeInsert();
    }

    public final int c() {
        return this.f25017l.executeUpdateDelete();
    }
}
