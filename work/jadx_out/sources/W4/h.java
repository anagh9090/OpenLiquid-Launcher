package W4;

import T4.A;
import T4.C0120a;
import T4.C0131l;
import T4.K;
import T4.r;
import android.content.Context;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.C0472ba;
import com.google.android.gms.internal.ads.C0646fa;
import com.google.android.gms.internal.ads.C0690ga;
import com.google.android.gms.internal.ads.C1110q;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.O4;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.Rv;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f3980a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3981b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3982c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3983d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3984f;
    public Object g;

    public h(Context context, E1.a aVar, String str, RunnableC1540zr runnableC1540zr) {
        this.f3981b = new Object();
        this.f3980a = 1;
        this.f3983d = str;
        this.f3982c = context.getApplicationContext();
        this.e = aVar;
        this.f3984f = runnableC1540zr;
    }

    public S3.i a() {
        boolean z5;
        String str;
        int i6;
        boolean contains;
        if (this.f3980a < ((List) this.e).size() || !((ArrayList) this.g).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            while (this.f3980a < ((List) this.e).size()) {
                if (this.f3980a < ((List) this.e).size()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                C0120a c0120a = (C0120a) this.f3981b;
                if (z5) {
                    List list = (List) this.e;
                    int i7 = this.f3980a;
                    this.f3980a = i7 + 1;
                    Proxy proxy = (Proxy) list.get(i7);
                    this.f3984f = new ArrayList();
                    if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
                        SocketAddress address = proxy.address();
                        if (address instanceof InetSocketAddress) {
                            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                            InetAddress address2 = inetSocketAddress.getAddress();
                            if (address2 == null) {
                                str = inetSocketAddress.getHostName();
                            } else {
                                str = address2.getHostAddress();
                            }
                            i6 = inetSocketAddress.getPort();
                        } else {
                            throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
                        }
                    } else {
                        r rVar = c0120a.f3369a;
                        str = rVar.f3456d;
                        i6 = rVar.e;
                    }
                    if (i6 >= 1 && i6 <= 65535) {
                        if (proxy.type() == Proxy.Type.SOCKS) {
                            ((List) this.f3984f).add(InetSocketAddress.createUnresolved(str, i6));
                        } else {
                            ((C0131l) this.f3983d).getClass();
                            c0120a.f3370b.getClass();
                            if (str != null) {
                                try {
                                    List asList = Arrays.asList(InetAddress.getAllByName(str));
                                    if (!asList.isEmpty()) {
                                        int size = asList.size();
                                        for (int i8 = 0; i8 < size; i8++) {
                                            ((List) this.f3984f).add(new InetSocketAddress((InetAddress) asList.get(i8), i6));
                                        }
                                    } else {
                                        throw new UnknownHostException(c0120a.f3370b + " returned no addresses for " + str);
                                    }
                                } catch (NullPointerException e) {
                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                                    unknownHostException.initCause(e);
                                    throw unknownHostException;
                                }
                            } else {
                                throw new UnknownHostException("hostname == null");
                            }
                        }
                        int size2 = ((List) this.f3984f).size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            K k5 = new K((C0120a) this.f3981b, proxy, (InetSocketAddress) ((List) this.f3984f).get(i9));
                            f5.h hVar = (f5.h) this.f3982c;
                            synchronized (hVar) {
                                contains = ((LinkedHashSet) hVar.f21401l).contains(k5);
                            }
                            if (contains) {
                                ((ArrayList) this.g).add(k5);
                            } else {
                                arrayList.add(k5);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            break;
                        }
                    } else {
                        throw new SocketException("No route to " + str + ":" + i6 + "; port is out of range");
                    }
                } else {
                    throw new SocketException("No route to " + c0120a.f3369a.f3456d + "; exhausted proxy configurations: " + ((List) this.e));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll((ArrayList) this.g);
                ((ArrayList) this.g).clear();
            }
            return new S3.i(arrayList);
        }
        throw new NoSuchElementException();
    }

    public C0646fa b() {
        E.k("getEngine: Trying to acquire lock");
        synchronized (this.f3981b) {
            try {
                E.k("getEngine: Lock acquired");
                E.k("refreshIfDestroyed: Trying to acquire lock");
                synchronized (this.f3981b) {
                    try {
                        E.k("refreshIfDestroyed: Lock acquired");
                        C0690ga c0690ga = (C0690ga) this.g;
                        if (c0690ga != null && this.f3980a == 0) {
                            c0690ga.k(new O4(14, this), new C1110q(29));
                        }
                    } finally {
                    }
                }
                E.k("refreshIfDestroyed: Lock released");
                C0690ga c0690ga2 = (C0690ga) this.g;
                if (c0690ga2 != null && ((AtomicInteger) c0690ga2.f6136l).get() != -1) {
                    int i6 = this.f3980a;
                    if (i6 == 0) {
                        E.k("getEngine (NO_UPDATE): Lock released");
                        return ((C0690ga) this.g).l();
                    }
                    if (i6 == 1) {
                        this.f3980a = 2;
                        c();
                        E.k("getEngine (PENDING_UPDATE): Lock released");
                        return ((C0690ga) this.g).l();
                    }
                    E.k("getEngine (UPDATING): Lock released");
                    return ((C0690ga) this.g).l();
                }
                this.f3980a = 2;
                this.g = c();
                E.k("getEngine (NULL or REJECTED): Lock released");
                return ((C0690ga) this.g).l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0690ga c() {
        InterfaceC1320ur j6 = com.google.android.gms.internal.ads.K.j((Context) this.f3982c, 6);
        j6.d();
        C0690ga c0690ga = new C0690ga();
        E.k("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        AbstractC0257Bd.e.execute(new Rv(7, this, c0690ga));
        E.k("loadNewJavascriptEngine: Promise created");
        c0690ga.k(new C0472ba(this, c0690ga, j6), new C0472ba(this, c0690ga, j6));
        return c0690ga;
    }

    public h(C0120a c0120a, f5.h hVar, A a6, C0131l c0131l) {
        List k5;
        List list = Collections.EMPTY_LIST;
        this.e = list;
        this.f3984f = list;
        this.g = new ArrayList();
        this.f3981b = c0120a;
        this.f3982c = hVar;
        this.f3983d = c0131l;
        List<Proxy> select = c0120a.g.select(c0120a.f3369a.l());
        if (select != null && !select.isEmpty()) {
            k5 = U4.b.j(select);
        } else {
            k5 = U4.b.k(Proxy.NO_PROXY);
        }
        this.e = k5;
        this.f3980a = 0;
    }
}
