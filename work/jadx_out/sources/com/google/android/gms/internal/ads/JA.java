package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class JA extends AbstractC0901lA {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Object, JA> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd;
    protected C1253tB zzt;

    public JA() {
        this.zzq = 0;
        this.zzd = -1;
        this.zzt = C1253tB.f14231f;
    }

    public static QA h(QA qa) {
        int i6;
        int size = qa.size();
        if (size == 0) {
            i6 = 10;
        } else {
            i6 = size + size;
        }
        return qa.a(i6);
    }

    public static Object j(Method method, AbstractC0901lA abstractC0901lA, Object... objArr) {
        try {
            return method.invoke(abstractC0901lA, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static JA m(Class cls) {
        JA ja = zzc.get(cls);
        if (ja == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ja = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (ja == null) {
            JA ja2 = (JA) ((JA) AbstractC1473yB.h(cls)).u(6, null);
            if (ja2 != null) {
                zzc.put(cls, ja2);
                return ja2;
            }
            throw new IllegalStateException();
        }
        return ja;
    }

    public static JA o(JA ja, AbstractC1296uA abstractC1296uA, CA ca) {
        AbstractC1370vx n2 = abstractC1296uA.n();
        JA p5 = p(ja, n2, ca);
        n2.B();
        v(p5);
        return p5;
    }

    public static JA p(JA ja, AbstractC1370vx abstractC1370vx, CA ca) {
        JA n2 = ja.n();
        try {
            InterfaceC1122qB a6 = C0772iB.f12463c.a(n2.getClass());
            Im im = (Im) abstractC1370vx.f15084b;
            if (im == null) {
                im = new Im(abstractC1370vx);
            }
            a6.d(n2, im, ca);
            a6.b(n2);
            return n2;
        } catch (TA e) {
            if (e.f10291k) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (C1209sB e4) {
            throw new IOException(e4.getMessage());
        } catch (IOException e6) {
            if (e6.getCause() instanceof TA) {
                throw ((TA) e6.getCause());
            }
            throw new IOException(e6.getMessage(), e6);
        } catch (RuntimeException e7) {
            if (e7.getCause() instanceof TA) {
                throw ((TA) e7.getCause());
            }
            throw e7;
        }
    }

    public static void q(Class cls, JA ja) {
        ja.k();
        zzc.put(cls, ja);
    }

    public static final boolean r(JA ja, boolean z5) {
        JA ja2 = null;
        byte byteValue = ((Byte) ja.u(1, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean i6 = C0772iB.f12463c.a(ja.getClass()).i(ja);
        if (z5) {
            if (true == i6) {
                ja2 = ja;
            }
            ja.u(2, ja2);
        }
        return i6;
    }

    public static void v(JA ja) {
        if (ja != null && !r(ja, true)) {
            throw new IOException(new C1209sB().getMessage());
        }
    }

    public static JA w(JA ja, byte[] bArr, int i6, CA ca) {
        if (i6 == 0) {
            return ja;
        }
        JA n2 = ja.n();
        try {
            InterfaceC1122qB a6 = C0772iB.f12463c.a(n2.getClass());
            a6.c(n2, bArr, 0, i6, new C0413a2(ca));
            a6.b(n2);
            return n2;
        } catch (TA e) {
            if (e.f10291k) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (C1209sB e4) {
            throw new IOException(e4.getMessage());
        } catch (IOException e6) {
            if (e6.getCause() instanceof TA) {
                throw ((TA) e6.getCause());
            }
            throw new IOException(e6.getMessage(), e6);
        } catch (IndexOutOfBoundsException unused) {
            throw TA.e();
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0901lA
    public final int a(InterfaceC1122qB interfaceC1122qB) {
        int g;
        int g5;
        if (s()) {
            if (interfaceC1122qB == null) {
                g5 = C0772iB.f12463c.a(getClass()).g(this);
            } else {
                g5 = interfaceC1122qB.g(this);
            }
            if (g5 >= 0) {
                return g5;
            }
            throw new IllegalStateException(Up.j(g5, "serialized size must be non-negative, was "));
        }
        int i6 = this.zzd;
        if ((i6 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i6 & Integer.MAX_VALUE;
        }
        if (interfaceC1122qB == null) {
            g = C0772iB.f12463c.a(getClass()).g(this);
        } else {
            g = interfaceC1122qB.g(this);
        }
        f(g);
        return g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C0772iB.f12463c.a(getClass()).j(this, (JA) obj);
    }

    public final void f(int i6) {
        if (i6 >= 0) {
            this.zzd = i6 | (this.zzd & zza);
            return;
        }
        throw new IllegalStateException(Up.j(i6, "serialized size must be non-negative, was "));
    }

    public final HA g() {
        return (HA) u(5, null);
    }

    public final int hashCode() {
        if (s()) {
            return C0772iB.f12463c.a(getClass()).e(this);
        }
        if (this.zzq == 0) {
            this.zzq = C0772iB.f12463c.a(getClass()).e(this);
        }
        return this.zzq;
    }

    public final InterfaceC0684gB i() {
        return (InterfaceC0684gB) u(7, null);
    }

    public final void k() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final HA l() {
        HA ha = (HA) u(5, null);
        if (ha.f8545k.equals(this)) {
            return ha;
        }
        ha.e();
        JA ja = ha.f8546l;
        C0772iB.f12463c.a(ja.getClass()).f(ja, this);
        return ha;
    }

    public final JA n() {
        return (JA) u(4, null);
    }

    public final boolean s() {
        return (this.zzd & zza) != 0;
    }

    public final void t(AA aa) {
        InterfaceC1122qB a6 = C0772iB.f12463c.a(getClass());
        Cl cl = aa.f7168l;
        if (cl == null) {
            cl = new Cl(aa);
        }
        a6.h(this, cl);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC0509cB.f11612a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC0509cB.c(this, sb, 0);
        return sb.toString();
    }

    public abstract Object u(int i6, JA ja);
}
