package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public int f6088a;

    /* renamed from: b, reason: collision with root package name */
    public int f6089b;

    /* renamed from: c, reason: collision with root package name */
    public final o f6090c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f6091d = new ArrayList();
    public final HashSet e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public boolean f6092f = false;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public final H f6093h;

    public M(int i6, int i7, H h6, K.c cVar) {
        this.f6088a = i6;
        this.f6089b = i7;
        this.f6090c = h6.f6073c;
        cVar.a(new I0.j(23, this));
        this.f6093h = h6;
    }

    public final void a() {
        if (!this.f6092f) {
            this.f6092f = true;
            HashSet hashSet = this.e;
            if (hashSet.isEmpty()) {
                b();
                return;
            }
            ArrayList arrayList = new ArrayList(hashSet);
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                K.c cVar = (K.c) obj;
                synchronized (cVar) {
                    try {
                        if (!cVar.f1800a) {
                            cVar.f1800a = true;
                            cVar.f1802c = true;
                            K.b bVar = cVar.f1801b;
                            if (bVar != null) {
                                try {
                                    bVar.f();
                                } catch (Throwable th) {
                                    synchronized (cVar) {
                                        cVar.f1802c = false;
                                        cVar.notifyAll();
                                        throw th;
                                    }
                                }
                            }
                            synchronized (cVar) {
                                cVar.f1802c = false;
                                cVar.notifyAll();
                            }
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (B.A(2)) {
                toString();
            }
            this.g = true;
            ArrayList arrayList = this.f6091d;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((Runnable) obj).run();
            }
        }
        this.f6093h.k();
    }

    public final void c(int i6, int i7) {
        int a6 = u.f.a(i7);
        o oVar = this.f6090c;
        if (a6 != 0) {
            if (a6 != 1) {
                if (a6 == 2) {
                    if (B.A(2)) {
                        Objects.toString(oVar);
                    }
                    this.f6088a = 1;
                    this.f6089b = 3;
                    return;
                }
                return;
            }
            if (this.f6088a == 1) {
                if (B.A(2)) {
                    Objects.toString(oVar);
                }
                this.f6088a = 2;
                this.f6089b = 2;
                return;
            }
            return;
        }
        if (this.f6088a != 1) {
            if (B.A(2)) {
                Objects.toString(oVar);
            }
            this.f6088a = i6;
        }
    }

    public final void d() {
        float f6;
        if (this.f6089b == 2) {
            H h6 = this.f6093h;
            o oVar = h6.f6073c;
            View findFocus = oVar.f6185P.findFocus();
            if (findFocus != null) {
                oVar.j().f6168k = findFocus;
                if (B.A(2)) {
                    findFocus.toString();
                    oVar.toString();
                }
            }
            View O5 = this.f6090c.O();
            if (O5.getParent() == null) {
                h6.b();
                O5.setAlpha(0.0f);
            }
            if (O5.getAlpha() == 0.0f && O5.getVisibility() == 0) {
                O5.setVisibility(4);
            }
            C0197n c0197n = oVar.f6188S;
            if (c0197n == null) {
                f6 = 1.0f;
            } else {
                f6 = c0197n.f6167j;
            }
            O5.setAlpha(f6);
        }
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Operation {");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} {mFinalState = ");
        int i6 = this.f6088a;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        str = "null";
                    } else {
                        str = "INVISIBLE";
                    }
                } else {
                    str = "GONE";
                }
            } else {
                str = "VISIBLE";
            }
        } else {
            str = "REMOVED";
        }
        sb.append(str);
        sb.append("} {mLifecycleImpact = ");
        int i7 = this.f6089b;
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    str2 = "null";
                } else {
                    str2 = "REMOVING";
                }
            } else {
                str2 = "ADDING";
            }
        } else {
            str2 = "NONE";
        }
        sb.append(str2);
        sb.append("} {mFragment = ");
        sb.append(this.f6090c);
        sb.append("}");
        return sb.toString();
    }
}
