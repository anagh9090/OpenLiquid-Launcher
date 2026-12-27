package x0;

import android.database.sqlite.SQLiteProgram;
import w0.InterfaceC2176c;

/* renamed from: x0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2229i implements InterfaceC2176c, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final SQLiteProgram f25016k;

    public C2229i(SQLiteProgram sQLiteProgram) {
        I4.d.e(sQLiteProgram, "delegate");
        this.f25016k = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f25016k.close();
    }

    @Override // w0.InterfaceC2176c
    public final void f(int i6, String str) {
        I4.d.e(str, "value");
        this.f25016k.bindString(i6, str);
    }

    @Override // w0.InterfaceC2176c
    public final void h(int i6) {
        this.f25016k.bindNull(i6);
    }

    @Override // w0.InterfaceC2176c
    public final void i(int i6, double d6) {
        this.f25016k.bindDouble(i6, d6);
    }

    @Override // w0.InterfaceC2176c
    public final void o(int i6, long j6) {
        this.f25016k.bindLong(i6, j6);
    }

    @Override // w0.InterfaceC2176c
    public final void q(int i6, byte[] bArr) {
        this.f25016k.bindBlob(i6, bArr);
    }
}
