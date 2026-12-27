package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.s3;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import r.AbstractC2043i;
import r.C2042h;
import r.C2044j;
import r.C2045k;
import s.AbstractC2098a;

/* renamed from: m.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1935q0 {

    /* renamed from: i, reason: collision with root package name */
    public static C1935q0 f22607i;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f22609a;

    /* renamed from: b, reason: collision with root package name */
    public C2044j f22610b;

    /* renamed from: c, reason: collision with root package name */
    public C2045k f22611c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakHashMap f22612d = new WeakHashMap(0);
    public TypedValue e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f22613f;
    public A1.p g;

    /* renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f22606h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    public static final C1931o0 f22608j = new s3(6);

    public static synchronized C1935q0 d() {
        C1935q0 c1935q0;
        synchronized (C1935q0.class) {
            try {
                if (f22607i == null) {
                    C1935q0 c1935q02 = new C1935q0();
                    f22607i = c1935q02;
                    j(c1935q02);
                }
                c1935q0 = f22607i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1935q0;
    }

    public static synchronized PorterDuffColorFilter h(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C1935q0.class) {
            C1931o0 c1931o0 = f22608j;
            c1931o0.getClass();
            int i7 = (31 + i6) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) c1931o0.h(Integer.valueOf(mode.hashCode() + i7));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i6, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(C1935q0 c1935q0) {
        if (Build.VERSION.SDK_INT < 24) {
            c1935q0.a("vector", new C1933p0(3));
            c1935q0.a("animated-vector", new C1933p0(2));
            c1935q0.a("animated-selector", new C1933p0(1));
            c1935q0.a("drawable", new C1933p0(0));
        }
    }

    public final void a(String str, C1933p0 c1933p0) {
        if (this.f22610b == null) {
            this.f22610b = new C2044j(0);
        }
        this.f22610b.put(str, c1933p0);
    }

    public final synchronized void b(Context context, long j6, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C2042h c2042h = (C2042h) this.f22612d.get(context);
                if (c2042h == null) {
                    c2042h = new C2042h();
                    this.f22612d.put(context, c2042h);
                }
                c2042h.i(j6, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable c(Context context, int i6) {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        context.getResources().getValue(i6, typedValue, true);
        long j6 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e = e(context, j6);
        if (e != null) {
            return e;
        }
        LayerDrawable layerDrawable = null;
        if (this.g != null) {
            if (i6 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{g(context, R.drawable.abc_cab_background_internal_bg), g(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i6 == R.drawable.abc_ratingbar_material) {
                layerDrawable = A1.p.f(this, context, R.dimen.abc_star_big);
            } else if (i6 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = A1.p.f(this, context, R.dimen.abc_star_medium);
            } else if (i6 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = A1.p.f(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j6, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j6) {
        C2042h c2042h = (C2042h) this.f22612d.get(context);
        if (c2042h == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c2042h.e(j6);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int b2 = AbstractC2098a.b(c2042h.f23568l, c2042h.f23570n, j6);
            if (b2 >= 0) {
                Object[] objArr = c2042h.f23569m;
                Object obj = objArr[b2];
                Object obj2 = AbstractC2043i.f23571a;
                if (obj != obj2) {
                    objArr[b2] = obj2;
                    c2042h.f23567k = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(int i6, Context context, boolean z5) {
        Drawable k5;
        try {
            if (!this.f22613f) {
                this.f22613f = true;
                Drawable g = g(context, R.drawable.abc_vector_test);
                if (g == null || (!(g instanceof C0.q) && !"android.graphics.drawable.VectorDrawable".equals(g.getClass().getName()))) {
                    this.f22613f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            k5 = k(context, i6);
            if (k5 == null) {
                k5 = c(context, i6);
            }
            if (k5 == null) {
                k5 = context.getDrawable(i6);
            }
            if (k5 != null) {
                k5 = n(context, i6, z5, k5);
            }
            if (k5 != null) {
                AbstractC1905b0.b(k5);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k5;
    }

    public final synchronized Drawable g(Context context, int i6) {
        return f(i6, context, false);
    }

    public final synchronized ColorStateList i(Context context, int i6) {
        ColorStateList colorStateList;
        C2045k c2045k;
        WeakHashMap weakHashMap = this.f22609a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (c2045k = (C2045k) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) c2045k.d(i6);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            A1.p pVar = this.g;
            if (pVar != null) {
                colorStateList2 = pVar.g(context, i6);
            }
            if (colorStateList2 != null) {
                if (this.f22609a == null) {
                    this.f22609a = new WeakHashMap();
                }
                C2045k c2045k2 = (C2045k) this.f22609a.get(context);
                if (c2045k2 == null) {
                    c2045k2 = new C2045k();
                    this.f22609a.put(context, c2045k2);
                }
                c2045k2.a(i6, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i6) {
        int next;
        C2044j c2044j = this.f22610b;
        if (c2044j != null && !c2044j.isEmpty()) {
            C2045k c2045k = this.f22611c;
            if (c2045k != null) {
                String str = (String) c2045k.d(i6);
                if (!"appcompat_skip_skip".equals(str)) {
                    if (str != null && this.f22610b.get(str) == null) {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                this.f22611c = new C2045k();
            }
            if (this.e == null) {
                this.e = new TypedValue();
            }
            TypedValue typedValue = this.e;
            Resources resources = context.getResources();
            resources.getValue(i6, typedValue, true);
            long j6 = (typedValue.assetCookie << 32) | typedValue.data;
            Drawable e = e(context, j6);
            if (e != null) {
                return e;
            }
            CharSequence charSequence = typedValue.string;
            if (charSequence != null && charSequence.toString().endsWith(".xml")) {
                try {
                    XmlResourceParser xml = resources.getXml(i6);
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        String name = xml.getName();
                        this.f22611c.a(i6, name);
                        C1933p0 c1933p0 = (C1933p0) this.f22610b.get(name);
                        if (c1933p0 != null) {
                            e = c1933p0.a(context, xml, asAttributeSet, context.getTheme());
                        }
                        if (e != null) {
                            e.setChangingConfigurations(typedValue.changingConfigurations);
                            b(context, j6, e);
                        }
                    } else {
                        throw new XmlPullParserException("No start tag found");
                    }
                } catch (Exception unused) {
                }
            }
            if (e == null) {
                this.f22611c.a(i6, "appcompat_skip_skip");
            }
            return e;
        }
        return null;
    }

    public final synchronized void l(Context context) {
        C2042h c2042h = (C2042h) this.f22612d.get(context);
        if (c2042h != null) {
            c2042h.b();
        }
    }

    public final synchronized void m(A1.p pVar) {
        this.g = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable n(Context context, int i6, boolean z5, Drawable drawable) {
        int i7;
        int i8;
        boolean z6;
        Drawable drawable2;
        ColorStateList i9 = i(context, i6);
        PorterDuff.Mode mode = null;
        if (i9 != null) {
            if (AbstractC1905b0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable R5 = android.support.v4.media.session.i.R(drawable);
            R5.setTintList(i9);
            if (this.g != null && i6 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                R5.setTintMode(mode);
            }
            return R5;
        }
        if (this.g != null) {
            if (i6 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int c6 = E0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C1944x.f22656b;
                A1.p.j(findDrawableByLayerId, c6, mode2);
                A1.p.j(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), E0.c(context, R.attr.colorControlNormal), mode2);
                A1.p.j(layerDrawable.findDrawableByLayerId(android.R.id.progress), E0.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i6 == R.drawable.abc_ratingbar_material || i6 == R.drawable.abc_ratingbar_indicator_material || i6 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int b2 = E0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C1944x.f22656b;
                A1.p.j(findDrawableByLayerId2, b2, mode3);
                A1.p.j(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), E0.c(context, R.attr.colorControlActivated), mode3);
                A1.p.j(layerDrawable2.findDrawableByLayerId(android.R.id.progress), E0.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        A1.p pVar = this.g;
        boolean z7 = false;
        if (pVar != null) {
            PorterDuff.Mode mode4 = C1944x.f22656b;
            if (A1.p.a((int[]) pVar.f54m, i6)) {
                i7 = R.attr.colorControlNormal;
            } else if (A1.p.a((int[]) pVar.f53l, i6)) {
                i7 = R.attr.colorControlActivated;
            } else {
                if (A1.p.a((int[]) pVar.f55n, i6)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else if (i6 == R.drawable.abc_list_divider_mtrl_alpha) {
                    i8 = Math.round(40.8f);
                    i7 = android.R.attr.colorForeground;
                    z6 = true;
                    if (z6) {
                        if (AbstractC1905b0.a(drawable)) {
                            drawable2 = drawable.mutate();
                        } else {
                            drawable2 = drawable;
                        }
                        drawable2.setColorFilter(C1944x.c(E0.c(context, i7), mode4));
                        if (i8 != -1) {
                            drawable2.setAlpha(i8);
                        }
                        z7 = true;
                    }
                } else if (i6 != R.drawable.abc_dialog_material_background) {
                    i7 = 0;
                    i8 = -1;
                    z6 = false;
                    if (z6) {
                    }
                }
                i7 = android.R.attr.colorBackground;
            }
            i8 = -1;
            z6 = true;
            if (z6) {
            }
        }
        if (!z7 && z5) {
            return null;
        }
        return drawable;
    }
}
