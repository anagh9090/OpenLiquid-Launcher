package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public class Dx extends C1059ot {

    /* renamed from: l, reason: collision with root package name */
    public final int f7846l;

    public Dx() {
        this.f7846l = 1;
    }

    public static Dx a(int i6, IOException iOException) {
        int i7;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i7 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i7 = 1004;
        } else if (message != null && L.j(message).matches("cleartext.*not permitted.*")) {
            i7 = 2007;
        } else {
            i7 = 2001;
        }
        if (i7 == 2007) {
            return new Dx("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007, 1);
        }
        return new Dx(i7, i6, iOException);
    }

    public Dx(int i6, int i7, IOException iOException) {
        super(i6 == 2000 ? i7 != 1 ? 2000 : 2001 : i6, iOException);
        this.f7846l = i7;
    }

    public Dx(String str, int i6, int i7) {
        super(str, i6 == 2000 ? i7 != 1 ? 2000 : 2001 : i6);
        this.f7846l = i7;
    }

    public Dx(String str, IOException iOException, int i6, int i7) {
        super(str, iOException, i6 == 2000 ? i7 != 1 ? 2000 : 2001 : i6);
        this.f7846l = i7;
    }
}
