package androidx.fragment.app;

import O.S;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import k0.AbstractC1854a;

/* renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0191h {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f6137a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6138b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6139c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f6140d = false;
    public boolean e = false;

    public C0191h(ViewGroup viewGroup) {
        this.f6137a = viewGroup;
    }

    public static C0191h f(ViewGroup viewGroup, T1.j jVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0191h) {
            return (C0191h) tag;
        }
        jVar.getClass();
        C0191h c0191h = new C0191h(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, c0191h);
        return c0191h;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [K.c, java.lang.Object] */
    public final void a(int i6, int i7, H h6) {
        synchronized (this.f6138b) {
            try {
                ?? obj = new Object();
                M d6 = d(h6.f6073c);
                if (d6 != null) {
                    d6.c(i6, i7);
                    return;
                }
                M m5 = new M(i6, i7, h6, obj);
                this.f6138b.add(m5);
                m5.f6091d.add(new L(this, m5, 0));
                m5.f6091d.add(new L(this, m5, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v9, types: [androidx.fragment.app.e, java.lang.Object, androidx.fragment.app.f] */
    public final void b(ArrayList arrayList, boolean z5) {
        int i6;
        boolean z6;
        boolean z7;
        int size = arrayList.size();
        boolean z8 = false;
        M m5 = null;
        M m6 = null;
        int i7 = 0;
        while (true) {
            i6 = 2;
            if (i7 >= size) {
                break;
            }
            Object obj = arrayList.get(i7);
            i7++;
            M m7 = (M) obj;
            int c6 = AbstractC1854a.c(m7.f6090c.f6185P);
            int a6 = u.f.a(m7.f6088a);
            if (a6 != 0) {
                if (a6 != 1) {
                    if (a6 != 2 && a6 != 3) {
                    }
                } else if (c6 != 2) {
                    m6 = m7;
                }
            }
            if (c6 == 2 && m5 == null) {
                m5 = m7;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(arrayList);
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            M m8 = (M) obj2;
            Object obj3 = new Object();
            m8.d();
            HashSet hashSet = m8.e;
            hashSet.add(obj3);
            ?? abstractC0189f = new AbstractC0189f(m8, obj3);
            abstractC0189f.f6133n = z8;
            abstractC0189f.f6132m = z5;
            arrayList2.add(abstractC0189f);
            Object obj4 = new Object();
            m8.d();
            hashSet.add(obj4);
            if (!z5 ? m8 == m6 : m8 == m5) {
                z7 = true;
            } else {
                z7 = false;
            }
            AbstractC0189f abstractC0189f2 = new AbstractC0189f(m8, obj4);
            int i9 = m8.f6088a;
            o oVar = m8.f6090c;
            if (i9 == 2) {
                if (z5) {
                    oVar.getClass();
                } else {
                    oVar.getClass();
                }
                if (z5) {
                    oVar.getClass();
                } else {
                    oVar.getClass();
                }
            } else if (z5) {
                oVar.getClass();
            } else {
                oVar.getClass();
            }
            if (z7) {
                if (z5) {
                    oVar.getClass();
                } else {
                    oVar.getClass();
                }
            }
            arrayList3.add(abstractC0189f2);
            m8.f6091d.add(new B3.g(this, arrayList4, m8, 13));
            z8 = false;
        }
        HashMap hashMap = new HashMap();
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj5 = arrayList3.get(i10);
            i10++;
            M m9 = (M) ((C0190g) obj5).f6135k;
            AbstractC1854a.c(m9.f6090c.f6185P);
            int i11 = m9.f6088a;
        }
        int size4 = arrayList3.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj6 = arrayList3.get(i12);
            i12++;
            C0190g c0190g = (C0190g) obj6;
            hashMap.put((M) c0190g.f6135k, Boolean.FALSE);
            c0190g.c();
        }
        boolean containsValue = hashMap.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = this.f6137a;
        Context context = viewGroup.getContext();
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList2.size();
        boolean z9 = false;
        int i13 = 0;
        while (i13 < size5) {
            Object obj7 = arrayList2.get(i13);
            i13++;
            C0188e c0188e = (C0188e) obj7;
            M m10 = (M) c0188e.f6135k;
            int c7 = AbstractC1854a.c(m10.f6090c.f6185P);
            int i14 = m10.f6088a;
            if (c7 != i14 && (c7 == i6 || i14 == i6)) {
                g2.g l2 = c0188e.l(context);
                if (l2 == null) {
                    c0188e.c();
                } else {
                    Animator animator = (Animator) l2.f21505m;
                    if (animator == null) {
                        arrayList5.add(c0188e);
                    } else {
                        M m11 = (M) c0188e.f6135k;
                        boolean equals = Boolean.TRUE.equals(hashMap.get(m11));
                        o oVar2 = m11.f6090c;
                        if (equals) {
                            if (B.A(2)) {
                                Objects.toString(oVar2);
                            }
                            c0188e.c();
                        } else {
                            if (m11.f6088a == 3) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                arrayList4.remove(m11);
                            }
                            View view = oVar2.f6185P;
                            viewGroup.startViewTransition(view);
                            animator.addListener(new C0186c(viewGroup, view, z6, m11, c0188e));
                            animator.setTarget(view);
                            animator.start();
                            ((K.c) c0188e.f6136l).a(new I0.j(21, animator));
                            z9 = true;
                        }
                    }
                }
            } else {
                c0188e.c();
            }
            i6 = 2;
        }
        int size6 = arrayList5.size();
        int i15 = 0;
        while (i15 < size6) {
            Object obj8 = arrayList5.get(i15);
            i15++;
            C0188e c0188e2 = (C0188e) obj8;
            M m12 = (M) c0188e2.f6135k;
            o oVar3 = m12.f6090c;
            if (containsValue) {
                if (B.A(2)) {
                    Objects.toString(oVar3);
                }
                c0188e2.c();
            } else if (z9) {
                if (B.A(2)) {
                    Objects.toString(oVar3);
                }
                c0188e2.c();
            } else {
                View view2 = oVar3.f6185P;
                g2.g l5 = c0188e2.l(context);
                l5.getClass();
                Animation animation = (Animation) l5.f21504l;
                animation.getClass();
                if (m12.f6088a != 1) {
                    view2.startAnimation(animation);
                    c0188e2.c();
                } else {
                    viewGroup.startViewTransition(view2);
                    q qVar = new q(animation, viewGroup, view2);
                    qVar.setAnimationListener(new AnimationAnimationListenerC0187d(viewGroup, view2, c0188e2));
                    view2.startAnimation(qVar);
                }
                ((K.c) c0188e2.f6136l).a(new g2.e(view2, viewGroup, c0188e2, 15));
            }
        }
        int size7 = arrayList4.size();
        int i16 = 0;
        while (i16 < size7) {
            Object obj9 = arrayList4.get(i16);
            i16++;
            M m13 = (M) obj9;
            AbstractC1854a.a(m13.f6088a, m13.f6090c.f6185P);
        }
        arrayList4.clear();
    }

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.f6137a;
        WeakHashMap weakHashMap = S.f2213a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f6140d = false;
            return;
        }
        synchronized (this.f6138b) {
            try {
                if (!this.f6138b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f6139c);
                    this.f6139c.clear();
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        M m5 = (M) obj;
                        if (B.A(2)) {
                            Objects.toString(m5);
                        }
                        m5.a();
                        if (!m5.g) {
                            this.f6139c.add(m5);
                        }
                    }
                    g();
                    ArrayList arrayList2 = new ArrayList(this.f6138b);
                    this.f6138b.clear();
                    this.f6139c.addAll(arrayList2);
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        ((M) obj2).d();
                    }
                    b(arrayList2, this.f6140d);
                    this.f6140d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final M d(o oVar) {
        ArrayList arrayList = this.f6138b;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            M m5 = (M) obj;
            if (m5.f6090c.equals(oVar) && !m5.f6092f) {
                return m5;
            }
        }
        return null;
    }

    public final void e() {
        ViewGroup viewGroup = this.f6137a;
        WeakHashMap weakHashMap = S.f2213a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f6138b) {
            try {
                g();
                ArrayList arrayList = this.f6138b;
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((M) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.f6139c);
                int size2 = arrayList2.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList2.get(i8);
                    i8++;
                    M m5 = (M) obj2;
                    if (B.A(2)) {
                        if (!isAttachedToWindow) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.f6137a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(m5);
                    }
                    m5.a();
                }
                ArrayList arrayList3 = new ArrayList(this.f6138b);
                int size3 = arrayList3.size();
                while (i6 < size3) {
                    Object obj3 = arrayList3.get(i6);
                    i6++;
                    M m6 = (M) obj3;
                    if (B.A(2)) {
                        if (!isAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f6137a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(m6);
                    }
                    m6.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.f6138b;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            M m5 = (M) obj;
            if (m5.f6089b == 2) {
                m5.c(AbstractC1854a.b(m5.f6090c.O().getVisibility()), 1);
            }
        }
    }
}
