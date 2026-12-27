package T1;

import A1.r;
import I2.C;
import O.InterfaceC0087u;
import W1.w;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import b1.InterfaceC0214a;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.material.tabs.TabLayout;
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;
import t2.AbstractC2127a;
import w3.a0;

/* loaded from: classes.dex */
public class j implements H1.b, H1.d, InterfaceC0087u, X0.g, Z2.n, R.h, InterfaceC0214a, com.bumptech.glide.b, com.bumptech.glide.manager.j {

    /* renamed from: l, reason: collision with root package name */
    public static j f3195l;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3196k;

    public /* synthetic */ j(int i6) {
        this.f3196k = i6;
    }

    public static int j(float[] fArr, float[] fArr2, float f6, float f7, float f8, float f9, int i6, int i7) {
        float p5 = p(f6, f7, f8, f9);
        float f10 = fArr2[2];
        if (f10 - p5 > 3.0f) {
            p5 += 6.2831855f;
        } else if (p5 < f10) {
            p5 = f10;
        }
        float f11 = fArr2[0];
        float f12 = fArr2[1];
        float f13 = p5 - f10;
        int i8 = i7;
        while (i8 < 60) {
            float f14 = i8 * 0.10471976f;
            if (f14 > p5) {
                break;
            }
            float f15 = 0.0f;
            if (f13 > 1.0E-6f) {
                f15 = com.bumptech.glide.e.g((f14 - f10) / f13, 0.0f, 1.0f);
            }
            int i9 = (i8 << 2) + i6;
            fArr[i9] = a0.a(f6, f11, f15, f11);
            fArr[i9 + 1] = a0.a(f7, f12, f15, f12);
            i8++;
        }
        fArr2[0] = f6;
        fArr2[1] = f7;
        fArr2[2] = p5;
        return i8;
    }

    public static void k(Path path, float f6, float f7, float f8) {
        float f9;
        float f10;
        j jVar = DigitalClockView.f19513p0;
        path.reset();
        float f11 = f6 - 0.0f;
        float f12 = f7 - 0.0f;
        if (f11 > 0.0f && f12 > 0.0f) {
            if (f8 < 0.0f) {
                f9 = 0.0f;
            } else {
                f9 = f8;
            }
            float f13 = f11 * 0.5f;
            float f14 = f12 * 0.5f;
            float min = Math.min(f13, f14);
            if (min > 0.0f) {
                float f15 = f9 / min;
                float f16 = 1.0f;
                if (f15 > 0.5f) {
                    f10 = 1.0f - (Math.min(1.0f, (f15 - 0.5f) / 0.4f) * 0.13877845f);
                } else {
                    f10 = 1.0f;
                }
                if (f15 > 0.6f) {
                    f16 = 1.0f + (Math.min(1.0f, (f15 - 0.6f) / 0.3f) * 0.042454004f);
                }
                float f17 = 0.0f + f11;
                float f18 = 0.0f + f12;
                float f19 = f9 / 100.0f;
                float f20 = 128.19f * f19 * f10;
                float f21 = f16 * 83.62f * f19;
                float f22 = f19 * 67.45f;
                float f23 = f19 * 51.16f;
                float f24 = f19 * 34.86f;
                float f25 = f19 * 22.07f;
                float f26 = f19 * 13.36f;
                float f27 = f19 * 4.64f;
                float max = Math.max(f13, f11 - f20);
                float max2 = Math.max(f14, f12 - f20);
                float min2 = Math.min(f13, f20);
                float min3 = Math.min(f14, f20);
                path.moveTo(f13 + 0.0f, 0.0f);
                path.lineTo(0.0f + max, 0.0f);
                path.cubicTo(f17 - f21, 0.0f, f17 - f22, 0.0f + f27, f17 - f23, 0.0f + f26);
                path.cubicTo(f17 - f24, 0.0f + f25, f17 - f25, 0.0f + f24, f17 - f26, 0.0f + f23);
                path.cubicTo(f17 - f27, 0.0f + f22, f17, 0.0f + f21, f17, 0.0f + min3);
                path.lineTo(f17, 0.0f + max2);
                path.cubicTo(f17, f18 - f21, f17 - f27, f18 - f22, f17 - f26, f18 - f23);
                path.cubicTo(f17 - f25, f18 - f24, f17 - f24, f18 - f25, f17 - f23, f18 - f26);
                path.cubicTo(f17 - f22, f18 - f27, f17 - f21, f18, 0.0f + max, f18);
                path.lineTo(0.0f + min2, f18);
                path.cubicTo(0.0f + f21, f18, 0.0f + f22, f18 - f27, 0.0f + f23, f18 - f26);
                path.cubicTo(0.0f + f24, f18 - f25, 0.0f + f25, f18 - f24, 0.0f + f26, f18 - f23);
                path.cubicTo(0.0f + f27, f18 - f22, 0.0f, f18 - f21, 0.0f, 0.0f + max2);
                path.lineTo(0.0f, 0.0f + min3);
                float f28 = 0.0f + f21;
                float f29 = 0.0f + f27;
                float f30 = 0.0f + f22;
                float f31 = 0.0f + f26;
                float f32 = 0.0f + f23;
                path.cubicTo(0.0f, f28, f29, f30, f31, f32);
                float f33 = 0.0f + f25;
                float f34 = 0.0f + f24;
                path.cubicTo(f33, f34, f34, f33, f32, f31);
                path.cubicTo(f30, f29, f28, 0.0f, 0.0f + min2, 0.0f);
                path.close();
            }
        }
    }

    public static RectF l(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (!tabLayout.f16311L && (view instanceof S2.k)) {
            S2.k kVar = (S2.k) view;
            int contentWidth = kVar.getContentWidth();
            int contentHeight = kVar.getContentHeight();
            int d6 = (int) C.d(kVar.getContext(), 24);
            if (contentWidth < d6) {
                contentWidth = d6;
            }
            int right = (kVar.getRight() + kVar.getLeft()) / 2;
            int bottom = (kVar.getBottom() + kVar.getTop()) / 2;
            int i6 = contentWidth / 2;
            return new RectF(right - i6, bottom - (contentHeight / 2), i6 + right, (right / 2) + bottom);
        }
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public static String m(String str) {
        int lastIndexOf;
        I4.d.e(str, "tzId");
        if (str.indexOf(47, 0) >= 0 && (lastIndexOf = str.lastIndexOf(47, str.length() - 1)) != -1) {
            str = str.substring(lastIndexOf + 1, str.length());
            I4.d.d(str, "substring(...)");
        }
        String replace = str.replace('_', ' ');
        I4.d.d(replace, "replace(...)");
        String obj = O4.g.t0(replace).toString();
        Locale locale = Locale.US;
        I4.d.d(locale, "US");
        String upperCase = obj.toUpperCase(locale);
        I4.d.d(upperCase, "toUpperCase(...)");
        if (upperCase.length() > 11) {
            String substring = upperCase.substring(0, 11);
            I4.d.d(substring, "substring(...)");
            return O4.g.t0(substring).toString();
        }
        if (upperCase.length() == 0) {
            return "LOCAL";
        }
        return upperCase;
    }

    public static void n(Context context) {
        w.e(context);
        synchronized (j.class) {
            try {
                if (f3195l == null) {
                    q.a(context);
                    j jVar = new j(0);
                    context.getApplicationContext();
                    f3195l = jVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static float p(float f6, float f7, float f8, float f9) {
        float atan2 = ((float) Math.atan2(f7 - f9, f6 - f8)) + 1.5707964f;
        if (atan2 < 0.0f) {
            return atan2 + 6.2831855f;
        }
        return atan2;
    }

    public static String q(String str, String str2) {
        if (str != null && str.length() != 0 && !str.equalsIgnoreCase("LOCAL")) {
            Locale locale = Locale.US;
            I4.d.d(locale, "US");
            String upperCase = str.toUpperCase(locale);
            I4.d.d(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        return m(str2);
    }

    public static final n s(PackageInfo packageInfo, n... nVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            o oVar = new o(packageInfo.signatures[0].toByteArray());
            for (int i6 = 0; i6 < nVarArr.length; i6++) {
                if (nVarArr[i6].equals(oVar)) {
                    return nVarArr[i6];
                }
            }
            return null;
        }
        return null;
    }

    public static final boolean t(Context context, Intent intent, D1.a aVar, D1.n nVar, boolean z5) {
        int i6;
        if (z5) {
            Uri data = intent.getData();
            try {
                r.f67A.f70c.getClass();
                i6 = J.B(context, data);
                if (aVar != null) {
                    aVar.h();
                }
            } catch (ActivityNotFoundException e) {
                E1.k.h(e.getMessage());
                i6 = 6;
            }
            if (nVar != null) {
                nVar.v(i6);
            }
            if (i6 == 5) {
                return true;
            }
            return false;
        }
        try {
            E.k("Launching an intent: " + intent.toURI());
            J j6 = r.f67A.f70c;
            J.p(context, intent);
            if (aVar != null) {
                aVar.h();
            }
            if (nVar != null) {
                nVar.w(true);
            }
            return true;
        } catch (ActivityNotFoundException e4) {
            E1.k.h(e4.getMessage());
            if (nVar != null) {
                nVar.w(false);
            }
            return false;
        }
    }

    public static final boolean u(Context context, D1.c cVar, D1.a aVar, D1.n nVar) {
        int i6 = 0;
        if (cVar == null) {
            E1.k.h("No intent data for launcher overlay.");
            return false;
        }
        AbstractC1293u7.a(context);
        boolean z5 = cVar.f856t;
        Intent intent = cVar.f854r;
        if (intent != null) {
            return t(context, intent, aVar, nVar, z5);
        }
        Intent intent2 = new Intent();
        String str = cVar.f848l;
        if (TextUtils.isEmpty(str)) {
            E1.k.h("Open GMSG did not contain a URL.");
            return false;
        }
        String str2 = cVar.f849m;
        if (!TextUtils.isEmpty(str2)) {
            intent2.setDataAndType(Uri.parse(str), str2);
        } else {
            intent2.setData(Uri.parse(str));
        }
        intent2.setAction("android.intent.action.VIEW");
        String str3 = cVar.f850n;
        if (!TextUtils.isEmpty(str3)) {
            intent2.setPackage(str3);
        }
        String str4 = cVar.f851o;
        if (!TextUtils.isEmpty(str4)) {
            String[] split = str4.split("/", 2);
            if (split.length < 2) {
                E1.k.h("Could not parse component name from open GMSG: ".concat(str4));
                return false;
            }
            intent2.setClassName(split[0], split[1]);
        }
        String str5 = cVar.f852p;
        if (!TextUtils.isEmpty(str5)) {
            try {
                i6 = Integer.parseInt(str5);
            } catch (NumberFormatException unused) {
                E1.k.h("Could not parse intent flags.");
            }
            intent2.addFlags(i6);
        }
        C1161r7 c1161r7 = AbstractC1293u7.f14562a4;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14555Z3)).booleanValue()) {
                J j6 = r.f67A.f70c;
                J.D(context, intent2);
            }
        }
        return t(context, intent2, aVar, nVar, z5);
    }

    public static final boolean w(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z5;
        n s4;
        boolean z6;
        if (packageInfo != null) {
            if (!"com.android.vending".equals(packageInfo.packageName) && !"com.google.android.gms".equals(packageInfo.packageName)) {
                z5 = true;
            } else {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null || (applicationInfo.flags & 129) == 0) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                z5 = z6;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
            z5 = true;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if (z5) {
                s4 = s(packageInfo2, p.f3207a);
            } else {
                s4 = s(packageInfo2, p.f3207a[0]);
            }
            if (s4 != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [o1.a, o1.e] */
    @Override // com.bumptech.glide.b
    public o1.e b() {
        return new o1.a();
    }

    @Override // com.bumptech.glide.manager.j
    public void f(com.bumptech.glide.manager.k kVar) {
        kVar.b();
    }

    @Override // b1.InterfaceC0214a
    public File i(X0.f fVar) {
        return null;
    }

    public Signature[] o(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public void r(TabLayout tabLayout, View view, View view2, float f6, Drawable drawable) {
        RectF l2 = l(tabLayout, view);
        RectF l5 = l(tabLayout, view2);
        drawable.setBounds(AbstractC2127a.c((int) l2.left, f6, (int) l5.left), drawable.getBounds().top, AbstractC2127a.c((int) l2.right, f6, (int) l5.right), drawable.getBounds().bottom);
    }

    @Override // Z2.n
    public Object v() {
        switch (this.f3196k) {
            case 16:
                return new TreeSet();
            case 17:
                return new ArrayDeque();
            case 18:
                return new ConcurrentSkipListMap();
            case 19:
                return new TreeMap();
            default:
                return new Z2.m(true);
        }
    }

    @Override // com.bumptech.glide.manager.j
    public void g(com.bumptech.glide.manager.k kVar) {
    }

    @Override // b1.InterfaceC0214a
    public void e(X0.f fVar, g2.e eVar) {
    }

    @Override // X0.g
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // O.InterfaceC0087u
    public void a(int i6, int i7, int i8, boolean z5) {
    }

    @Override // R.h
    public void c(NestedScrollView nestedScrollView, int i6, int i7, int i8) {
    }

    @Override // O.InterfaceC0087u
    public void h(int i6, int i7, int i8, int i9) {
    }
}
