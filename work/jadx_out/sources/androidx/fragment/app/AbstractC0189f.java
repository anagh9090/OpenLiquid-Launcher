package androidx.fragment.app;

import android.content.Context;
import android.net.Uri;
import android.os.IBinder;
import android.view.MenuItem;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1370vx;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.C1049oj;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.InterfaceC0271Dd;
import com.google.android.gms.internal.ads.InterfaceC0278Ed;
import com.google.android.gms.internal.ads.Rv;
import com.google.android.gms.internal.ads.Up;
import e1.C1730d;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;
import r.C2044j;

/* renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0189f implements d1.t {

    /* renamed from: k, reason: collision with root package name */
    public final Object f6135k;

    /* renamed from: l, reason: collision with root package name */
    public Object f6136l;

    public AbstractC0189f(C1049oj c1049oj, com.google.android.gms.ads.internal.util.H h6) {
        this.f6136l = c1049oj;
        this.f6135k = h6;
    }

    public void c() {
        M m5 = (M) this.f6135k;
        HashSet hashSet = m5.e;
        if (hashSet.remove((K.c) this.f6136l) && hashSet.isEmpty()) {
            m5.b();
        }
    }

    public MenuItem d(MenuItem menuItem) {
        if (menuItem instanceof J.a) {
            J.a aVar = (J.a) menuItem;
            if (((C2044j) this.f6136l) == null) {
                this.f6136l = new C2044j(0);
            }
            MenuItem menuItem2 = (MenuItem) ((C2044j) this.f6136l).get(menuItem);
            if (menuItem2 == null) {
                l.r rVar = new l.r((Context) this.f6135k, aVar);
                ((C2044j) this.f6136l).put(aVar, rVar);
                return rVar;
            }
            return menuItem2;
        }
        return menuItem;
    }

    public abstract Object e(IBinder iBinder);

    public Object f(Context context) {
        if (this.f6136l == null) {
            W1.w.e(context);
            Context a6 = T1.i.a(context);
            if (a6 != null) {
                try {
                    this.f6136l = e((IBinder) a6.getClassLoader().loadClass((String) this.f6135k).newInstance());
                } catch (ClassNotFoundException e) {
                    throw new Exception("Could not load creator class.", e);
                } catch (IllegalAccessException e4) {
                    throw new Exception("Could not access creator.", e4);
                } catch (InstantiationException e6) {
                    throw new Exception("Could not instantiate creator.", e6);
                }
            } else {
                throw new Exception("Could not get remote context.");
            }
        }
        return this.f6136l;
    }

    public abstract AbstractC1370vx g(int i6, byte[] bArr);

    public byte[] h(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        int i6;
        int i7;
        if (byteBuffer.remaining() >= 16) {
            int position = byteBuffer.position();
            byte[] bArr3 = new byte[16];
            byteBuffer.position(byteBuffer.limit() - 16);
            byteBuffer.get(bArr3);
            byteBuffer.position(position);
            byteBuffer.limit(byteBuffer.limit() - 16);
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            try {
                byte[] bArr4 = new byte[32];
                ((AbstractC1370vx) this.f6136l).k(0, bArr).get(bArr4);
                int length = bArr2.length;
                int i8 = length & 15;
                if (i8 == 0) {
                    i6 = length;
                } else {
                    i6 = (length + 16) - i8;
                }
                int remaining = byteBuffer.remaining();
                int i9 = remaining % 16;
                if (i9 == 0) {
                    i7 = remaining;
                } else {
                    i7 = (remaining + 16) - i9;
                }
                int i10 = i7 + i6;
                ByteBuffer order = ByteBuffer.allocate(i10 + 16).order(ByteOrder.LITTLE_ENDIAN);
                order.put(bArr2);
                order.position(i6);
                order.put(byteBuffer);
                order.position(i10);
                order.putLong(length);
                order.putLong(remaining);
                if (MessageDigest.isEqual(Ct.v(bArr4, order.array()), bArr3)) {
                    byteBuffer.position(position);
                    AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f6135k;
                    abstractC1370vx.getClass();
                    ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
                    if (bArr.length == abstractC1370vx.g()) {
                        int remaining2 = byteBuffer.remaining();
                        int i11 = remaining2 / 64;
                        for (int i12 = 0; i12 < i11 + 1; i12++) {
                            ByteBuffer k5 = abstractC1370vx.k(abstractC1370vx.f15083a + i12, bArr);
                            if (i12 == i11) {
                                Ct.q(allocate, byteBuffer, k5, remaining2 % 64);
                            } else {
                                Ct.q(allocate, byteBuffer, k5, 64);
                            }
                        }
                        return allocate.array();
                    }
                    throw new GeneralSecurityException(Up.j(abstractC1370vx.g(), "The nonce length (in bytes) must be "));
                }
                throw new GeneralSecurityException("invalid MAC");
            } catch (GeneralSecurityException e) {
                throw new AEADBadTagException(e.toString());
            }
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public void i() {
        ((C0264Cd) this.f6135k).c(new Exception());
    }

    public void j(String str, Throwable th) {
        ((C0264Cd) this.f6135k).c(th);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.S6)).booleanValue()) {
            A1.r.f67A.g.h(str, th);
        }
    }

    public void k(InterfaceC0278Ed interfaceC0278Ed, InterfaceC0271Dd interfaceC0271Dd) {
        C1049oj c1049oj = new C1049oj(9, interfaceC0278Ed, interfaceC0271Dd);
        C0264Cd c0264Cd = (C0264Cd) this.f6135k;
        c0264Cd.a(new Rv(0, c0264Cd, c1049oj), AbstractC0257Bd.f7313f);
    }

    @Override // d1.t
    public d1.s w(d1.y yVar) {
        Class cls = (Class) this.f6136l;
        return new C1730d((Context) this.f6135k, yVar.b(File.class, cls), yVar.b(Uri.class, cls), cls);
    }

    public /* synthetic */ AbstractC0189f(Object obj) {
        this.f6135k = obj;
    }

    public /* synthetic */ AbstractC0189f(Object obj, Object obj2) {
        this.f6135k = obj;
        this.f6136l = obj2;
    }

    public AbstractC0189f() {
        C0264Cd c0264Cd = new C0264Cd();
        this.f6135k = c0264Cd;
        this.f6136l = new AtomicInteger(0);
        C0922lo c0922lo = new C0922lo(16, this);
        c0264Cd.a(new Rv(0, c0264Cd, c0922lo), AbstractC0257Bd.f7313f);
    }

    public AbstractC0189f(byte[] bArr) {
        if (At.j(1)) {
            this.f6135k = g(1, bArr);
            this.f6136l = g(0, bArr);
            return;
        }
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }
}
