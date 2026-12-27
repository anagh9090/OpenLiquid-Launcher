package O;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public class q0 extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2284o;

    /* renamed from: p, reason: collision with root package name */
    public final Window f2285p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f2286q;

    public q0(Window window, f5.h hVar, int i6) {
        WindowInsetsController insetsController;
        this.f2284o = i6;
        switch (i6) {
            case 1:
                insetsController = window.getInsetsController();
                this.f2286q = insetsController;
                this.f2285p = window;
                return;
            default:
                this.f2285p = window;
                this.f2286q = hVar;
                return;
        }
    }

    @Override // c2.a
    public final void C() {
        switch (this.f2284o) {
            case 0:
                for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                    if ((2 & i6) != 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 8) {
                                    ((R0.f) ((f5.h) this.f2286q).f21401l).u();
                                }
                            } else {
                                o0(2);
                            }
                        } else {
                            o0(4);
                        }
                    }
                }
                return;
            default:
                ((WindowInsetsController) this.f2286q).hide(2);
                return;
        }
    }

    @Override // c2.a
    public void Y(boolean z5) {
        switch (this.f2284o) {
            case 1:
                Window window = this.f2285p;
                if (z5) {
                    if (window != null) {
                        o0(16);
                    }
                    ((WindowInsetsController) this.f2286q).setSystemBarsAppearance(16, 16);
                    return;
                } else {
                    if (window != null) {
                        p0(16);
                    }
                    ((WindowInsetsController) this.f2286q).setSystemBarsAppearance(0, 16);
                    return;
                }
            default:
                return;
        }
    }

    @Override // c2.a
    public void Z(boolean z5) {
        switch (this.f2284o) {
            case 1:
                Window window = this.f2285p;
                if (z5) {
                    if (window != null) {
                        o0(8192);
                    }
                    ((WindowInsetsController) this.f2286q).setSystemBarsAppearance(8, 8);
                    return;
                } else {
                    if (window != null) {
                        p0(8192);
                    }
                    ((WindowInsetsController) this.f2286q).setSystemBarsAppearance(0, 8);
                    return;
                }
            default:
                return;
        }
    }

    @Override // c2.a
    public void b0() {
        switch (this.f2284o) {
            case 0:
                this.f2285p.getDecorView().setTag(356039078, 1);
                p0(4096);
                o0(2048);
                return;
            default:
                Window window = this.f2285p;
                if (window == null) {
                    ((WindowInsetsController) this.f2286q).setSystemBarsBehavior(1);
                    return;
                }
                window.getDecorView().setTag(356039078, 1);
                p0(4096);
                o0(2048);
                return;
        }
    }

    @Override // c2.a
    public final void d0() {
        switch (this.f2284o) {
            case 0:
                for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                    if ((2 & i6) != 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 8) {
                                    ((R0.f) ((f5.h) this.f2286q).f21401l).C();
                                }
                            } else {
                                p0(2);
                            }
                        } else {
                            p0(4);
                            this.f2285p.clearFlags(1024);
                        }
                    }
                }
                return;
            default:
                ((WindowInsetsController) this.f2286q).show(2);
                return;
        }
    }

    public final void o0(int i6) {
        switch (this.f2284o) {
            case 0:
                View decorView = this.f2285p.getDecorView();
                decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
                return;
            default:
                View decorView2 = this.f2285p.getDecorView();
                decorView2.setSystemUiVisibility(i6 | decorView2.getSystemUiVisibility());
                return;
        }
    }

    public final void p0(int i6) {
        switch (this.f2284o) {
            case 0:
                View decorView = this.f2285p.getDecorView();
                decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
                return;
            default:
                View decorView2 = this.f2285p.getDecorView();
                decorView2.setSystemUiVisibility((~i6) & decorView2.getSystemUiVisibility());
                return;
        }
    }
}
