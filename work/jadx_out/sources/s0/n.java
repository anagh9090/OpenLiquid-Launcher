package s0;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import w0.InterfaceC2176c;
import w0.InterfaceC2177d;

/* loaded from: classes.dex */
public final class n implements InterfaceC2177d, InterfaceC2176c, AutoCloseable {

    /* renamed from: s, reason: collision with root package name */
    public static final TreeMap f23963s = new TreeMap();

    /* renamed from: k, reason: collision with root package name */
    public final int f23964k;

    /* renamed from: l, reason: collision with root package name */
    public volatile String f23965l;

    /* renamed from: m, reason: collision with root package name */
    public final long[] f23966m;

    /* renamed from: n, reason: collision with root package name */
    public final double[] f23967n;

    /* renamed from: o, reason: collision with root package name */
    public final String[] f23968o;

    /* renamed from: p, reason: collision with root package name */
    public final byte[][] f23969p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f23970q;

    /* renamed from: r, reason: collision with root package name */
    public int f23971r;

    public n(int i6) {
        this.f23964k = i6;
        int i7 = i6 + 1;
        this.f23970q = new int[i7];
        this.f23966m = new long[i7];
        this.f23967n = new double[i7];
        this.f23968o = new String[i7];
        this.f23969p = new byte[i7];
    }

    public static final n g(int i6, String str) {
        TreeMap treeMap = f23963s;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i6));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                n nVar = (n) ceilingEntry.getValue();
                nVar.f23965l = str;
                nVar.f23971r = i6;
                return nVar;
            }
            n nVar2 = new n(i6);
            nVar2.f23965l = str;
            nVar2.f23971r = i6;
            return nVar2;
        }
    }

    @Override // w0.InterfaceC2177d
    public final void a(InterfaceC2176c interfaceC2176c) {
        int i6 = this.f23971r;
        if (1 <= i6) {
            int i7 = 1;
            while (true) {
                int i8 = this.f23970q[i7];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                if (i8 == 5) {
                                    byte[] bArr = this.f23969p[i7];
                                    if (bArr != null) {
                                        interfaceC2176c.q(i7, bArr);
                                    } else {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                }
                            } else {
                                String str = this.f23968o[i7];
                                if (str != null) {
                                    interfaceC2176c.f(i7, str);
                                } else {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                            }
                        } else {
                            interfaceC2176c.i(i7, this.f23967n[i7]);
                        }
                    } else {
                        interfaceC2176c.o(i7, this.f23966m[i7]);
                    }
                } else {
                    interfaceC2176c.h(i7);
                }
                if (i7 != i6) {
                    i7++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // w0.InterfaceC2177d
    public final String c() {
        String str = this.f23965l;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // w0.InterfaceC2176c
    public final void f(int i6, String str) {
        I4.d.e(str, "value");
        this.f23970q[i6] = 4;
        this.f23968o[i6] = str;
    }

    @Override // w0.InterfaceC2176c
    public final void h(int i6) {
        this.f23970q[i6] = 1;
    }

    @Override // w0.InterfaceC2176c
    public final void i(int i6, double d6) {
        this.f23970q[i6] = 3;
        this.f23967n[i6] = d6;
    }

    public final void j() {
        TreeMap treeMap = f23963s;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f23964k), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                I4.d.d(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i6 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i6;
                }
            }
        }
    }

    @Override // w0.InterfaceC2176c
    public final void o(int i6, long j6) {
        this.f23970q[i6] = 2;
        this.f23966m[i6] = j6;
    }

    @Override // w0.InterfaceC2176c
    public final void q(int i6, byte[] bArr) {
        this.f23970q[i6] = 5;
        this.f23969p[i6] = bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
