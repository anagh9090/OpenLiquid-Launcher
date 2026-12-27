package f3;

import com.google.android.gms.internal.ads.C0629f0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: f3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1743d {

    /* renamed from: a, reason: collision with root package name */
    public volatile int f21364a = -1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.f0] */
    public static final void c(AbstractC1743d abstractC1743d, byte[] bArr, int i6) {
        try {
            ?? obj = new Object();
            obj.f12089f = Integer.MAX_VALUE;
            obj.f12085a = bArr;
            obj.f12086b = i6;
            obj.f12088d = 0;
            abstractC1743d.b(obj);
            if (obj.e == 0) {
            } else {
                throw new IOException("Protocol message end-group tag did not match expected tag.");
            }
        } catch (C1742c e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final byte[] d(AbstractC1743d abstractC1743d) {
        int a6 = abstractC1743d.a();
        abstractC1743d.f21364a = a6;
        byte[] bArr = new byte[a6];
        try {
            C1740a c1740a = new C1740a(a6, bArr);
            abstractC1743d.e(c1740a);
            if (c1740a.f21361k.remaining() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract int a();

    public abstract AbstractC1743d b(C0629f0 c0629f0);

    public final Object clone() {
        return (AbstractC1743d) super.clone();
    }

    public abstract void e(C1740a c1740a);

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            e.b(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            return "Error printing proto: " + e.getMessage();
        } catch (InvocationTargetException e4) {
            return "Error printing proto: " + e4.getMessage();
        }
    }
}
