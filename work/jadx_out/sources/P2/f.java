package P2;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class f extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public k f2404a;

    /* renamed from: b, reason: collision with root package name */
    public F2.a f2405b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f2406c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f2407d;
    public ColorStateList e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f2408f;
    public Rect g;

    /* renamed from: h, reason: collision with root package name */
    public float f2409h;

    /* renamed from: i, reason: collision with root package name */
    public float f2410i;

    /* renamed from: j, reason: collision with root package name */
    public float f2411j;

    /* renamed from: k, reason: collision with root package name */
    public int f2412k;

    /* renamed from: l, reason: collision with root package name */
    public float f2413l;

    /* renamed from: m, reason: collision with root package name */
    public float f2414m;

    /* renamed from: n, reason: collision with root package name */
    public int f2415n;

    /* renamed from: o, reason: collision with root package name */
    public int f2416o;

    /* renamed from: p, reason: collision with root package name */
    public int f2417p;

    /* renamed from: q, reason: collision with root package name */
    public Paint.Style f2418q;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f2430o = true;
        return gVar;
    }
}
