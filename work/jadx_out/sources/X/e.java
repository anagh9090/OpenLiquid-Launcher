package X;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.appslibrary.SearchBoxBackground;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import java.util.ArrayList;
import w3.U;
import w3.W;
import y3.C2253a;
import z3.InterfaceC2272b;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: l, reason: collision with root package name */
    public static final c f4008l = new c(1);

    /* renamed from: m, reason: collision with root package name */
    public static final c f4009m = new c(2);

    /* renamed from: n, reason: collision with root package name */
    public static final c f4010n = new c(3);

    /* renamed from: o, reason: collision with root package name */
    public static final c f4011o = new c(4);

    /* renamed from: p, reason: collision with root package name */
    public static final c f4012p = new c(5);

    /* renamed from: q, reason: collision with root package name */
    public static final c f4013q = new c(6);

    /* renamed from: r, reason: collision with root package name */
    public static final c f4014r = new c(7);

    /* renamed from: s, reason: collision with root package name */
    public static final c f4015s = new c(0);

    /* renamed from: c, reason: collision with root package name */
    public final Object f4018c;

    /* renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.e f4019d;
    public float g;

    /* renamed from: j, reason: collision with root package name */
    public f f4023j;

    /* renamed from: k, reason: collision with root package name */
    public float f4024k;

    /* renamed from: a, reason: collision with root package name */
    public float f4016a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public float f4017b = Float.MAX_VALUE;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public long f4020f = 0;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f4021h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f4022i = new ArrayList();

    public e(Object obj, com.bumptech.glide.e eVar) {
        this.f4018c = obj;
        this.f4019d = eVar;
        if (eVar != f4012p && eVar != f4013q && eVar != f4014r) {
            if (eVar == f4015s) {
                this.g = 0.00390625f;
            } else if (eVar != f4010n && eVar != f4011o) {
                this.g = 1.0f;
            } else {
                this.g = 0.00390625f;
            }
        } else {
            this.g = 0.1f;
        }
        this.f4023j = null;
        this.f4024k = Float.MAX_VALUE;
    }

    public final void a(float f6) {
        if (this.e) {
            this.f4024k = f6;
            return;
        }
        if (this.f4023j == null) {
            this.f4023j = new f(f6);
        }
        this.f4023j.f4031i = f6;
        e();
    }

    public final void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.e) {
                c(true);
                return;
            }
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    public final void c(boolean z5) {
        SearchBoxBackground searchBoxBackground;
        this.e = false;
        ThreadLocal threadLocal = b.f4001f;
        if (threadLocal.get() == null) {
            threadLocal.set(new b());
        }
        b bVar = (b) threadLocal.get();
        bVar.f4002a.remove(this);
        ArrayList arrayList = bVar.f4003b;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
            bVar.e = true;
        }
        this.f4020f = 0L;
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.f4021h;
            if (i6 < arrayList2.size()) {
                if (arrayList2.get(i6) != null) {
                    U u4 = (U) arrayList2.get(i6);
                    switch (u4.f24699a) {
                        case 0:
                            W w5 = (W) u4.f24700b;
                            if (!z5) {
                                SearchViewLayout searchViewLayout = w5.f24715m;
                                if (searchViewLayout != null && searchViewLayout.getVisibility() == 0) {
                                    SearchViewLayout searchViewLayout2 = w5.f24715m;
                                    if (searchViewLayout2.f20355k != L3.f.f2066n) {
                                        if (Launcher.isUseLiquidGlass && (searchBoxBackground = searchViewLayout2.f20363s) != null) {
                                            searchBoxBackground.b0();
                                        }
                                        searchViewLayout2.N(true);
                                        searchViewLayout2.M(false);
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            } else {
                                w5.getClass();
                                break;
                            }
                            break;
                        default:
                            if (!z5) {
                                BouncyRecyclerView bouncyRecyclerView = (BouncyRecyclerView) u4.f24700b;
                                Integer num = bouncyRecyclerView.f19317a1;
                                if (num != null && num.intValue() == 0) {
                                    if (bouncyRecyclerView.getTranslationX() != 0.0f) {
                                        bouncyRecyclerView.setTranslationX(0.0f);
                                    }
                                } else if (bouncyRecyclerView.getTranslationY() != 0.0f) {
                                    bouncyRecyclerView.setTranslationY(0.0f);
                                }
                                bouncyRecyclerView.J0();
                                InterfaceC2272b interfaceC2272b = bouncyRecyclerView.f19313W0;
                                if (interfaceC2272b != null) {
                                    interfaceC2272b.n();
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                int i7 = BouncyRecyclerView.f19311u1;
                                break;
                            }
                    }
                }
                i6++;
            } else {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    if (arrayList2.get(size) == null) {
                        arrayList2.remove(size);
                    }
                }
                return;
            }
        }
    }

    public final void d(float f6) {
        ArrayList arrayList;
        this.f4019d.U(this.f4018c, f6);
        int i6 = 0;
        while (true) {
            arrayList = this.f4022i;
            if (i6 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i6) != null) {
                BouncyRecyclerView bouncyRecyclerView = ((C2253a) arrayList.get(i6)).f25131a;
                Integer num = bouncyRecyclerView.f19317a1;
                if (num != null) {
                    num.intValue();
                }
                bouncyRecyclerView.J0();
                InterfaceC2272b interfaceC2272b = bouncyRecyclerView.f19313W0;
                if (interfaceC2272b != null) {
                    interfaceC2272b.n();
                }
            }
            i6++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void e() {
        f fVar = this.f4023j;
        if (fVar != null) {
            double d6 = (float) fVar.f4031i;
            if (d6 <= Float.MAX_VALUE) {
                if (d6 >= -3.4028235E38f) {
                    double abs = Math.abs(this.g * 0.75f);
                    fVar.f4028d = abs;
                    fVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z5 = this.e;
                        if (!z5 && !z5) {
                            this.e = true;
                            float I5 = this.f4019d.I(this.f4018c);
                            this.f4017b = I5;
                            if (I5 <= Float.MAX_VALUE && I5 >= -3.4028235E38f) {
                                ThreadLocal threadLocal = b.f4001f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new b());
                                }
                                b bVar = (b) threadLocal.get();
                                ArrayList arrayList = bVar.f4003b;
                                if (arrayList.size() == 0) {
                                    if (bVar.f4005d == null) {
                                        bVar.f4005d = new g2.e(bVar.f4004c);
                                    }
                                    g2.e eVar = bVar.f4005d;
                                    ((Choreographer) eVar.f21498m).postFrameCallback((a) eVar.f21499n);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }
}
