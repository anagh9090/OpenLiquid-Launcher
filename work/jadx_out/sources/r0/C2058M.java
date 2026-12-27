package r0;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: r0.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2058M extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public e0 f23611a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f23612b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23613c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23614d;

    public C2058M(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23612b = new Rect();
        this.f23613c = true;
        this.f23614d = false;
    }

    public C2058M(int i6, int i7) {
        super(i6, i7);
        this.f23612b = new Rect();
        this.f23613c = true;
        this.f23614d = false;
    }

    public C2058M(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f23612b = new Rect();
        this.f23613c = true;
        this.f23614d = false;
    }

    public C2058M(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f23612b = new Rect();
        this.f23613c = true;
        this.f23614d = false;
    }

    public C2058M(C2058M c2058m) {
        super((ViewGroup.LayoutParams) c2058m);
        this.f23612b = new Rect();
        this.f23613c = true;
        this.f23614d = false;
    }
}
