package F2;

import android.content.Context;
import android.util.TypedValue;
import com.google.android.renderscript.R;
import e2.e;
import e5.b;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final int f1199f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1200a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1201b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1202c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1203d;
    public final float e;

    public a(Context context) {
        boolean z5;
        TypedValue K5 = e.K(context, R.attr.elevationOverlayEnabled);
        if (K5 != null && K5.type == 18 && K5.data != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        int u4 = b.u(context, R.attr.elevationOverlayColor, 0);
        int u5 = b.u(context, R.attr.elevationOverlayAccentColor, 0);
        int u6 = b.u(context, R.attr.colorSurface, 0);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f1200a = z5;
        this.f1201b = u4;
        this.f1202c = u5;
        this.f1203d = u6;
        this.e = f6;
    }
}
