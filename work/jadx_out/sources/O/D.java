package O;

import android.text.TextUtils;
import android.view.View;

/* loaded from: classes.dex */
public final class D extends F {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2200o;

    public D(int i6, Class cls, int i7, int i8, int i9) {
        this.f2200o = i9;
        this.f2202k = i6;
        this.f2205n = cls;
        this.f2204m = i7;
        this.f2203l = i8;
    }

    @Override // O.F
    public final Object c(View view) {
        switch (this.f2200o) {
            case 0:
                return Boolean.valueOf(M.c(view));
            case 1:
                return M.a(view);
            case 2:
                return O.b(view);
            default:
                return Boolean.valueOf(M.b(view));
        }
    }

    @Override // O.F
    public final void d(View view, Object obj) {
        switch (this.f2200o) {
            case 0:
                M.f(view, ((Boolean) obj).booleanValue());
                return;
            case 1:
                M.e(view, (CharSequence) obj);
                return;
            case 2:
                O.c(view, (CharSequence) obj);
                return;
            default:
                M.d(view, ((Boolean) obj).booleanValue());
                return;
        }
    }

    @Override // O.F
    public final boolean g(Object obj, Object obj2) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        switch (this.f2200o) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                boolean z9 = false;
                if (bool != null && bool.booleanValue()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (bool2 != null && bool2.booleanValue()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z5 == z6) {
                    z9 = true;
                }
                return !z9;
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 2:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                boolean z10 = false;
                if (bool3 != null && bool3.booleanValue()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (bool4 != null && bool4.booleanValue()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z7 == z8) {
                    z10 = true;
                }
                return !z10;
        }
    }
}
