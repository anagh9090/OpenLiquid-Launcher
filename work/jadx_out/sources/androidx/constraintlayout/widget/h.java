package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final float f5692a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5693b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5694c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5695d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final p f5696f;

    public h(Context context, XmlResourceParser xmlResourceParser) {
        this.f5692a = Float.NaN;
        this.f5693b = Float.NaN;
        this.f5694c = Float.NaN;
        this.f5695d = Float.NaN;
        this.e = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), t.f5839v);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.e);
                this.e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    p pVar = new p();
                    this.f5696f = pVar;
                    pVar.e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f5695d = obtainStyledAttributes.getDimension(index, this.f5695d);
            } else if (index == 2) {
                this.f5693b = obtainStyledAttributes.getDimension(index, this.f5693b);
            } else if (index == 3) {
                this.f5694c = obtainStyledAttributes.getDimension(index, this.f5694c);
            } else if (index == 4) {
                this.f5692a = obtainStyledAttributes.getDimension(index, this.f5692a);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final boolean a(float f6, float f7) {
        float f8 = this.f5692a;
        if (!Float.isNaN(f8) && f6 < f8) {
            return false;
        }
        float f9 = this.f5693b;
        if (!Float.isNaN(f9) && f7 < f9) {
            return false;
        }
        float f10 = this.f5694c;
        if (!Float.isNaN(f10) && f6 > f10) {
            return false;
        }
        float f11 = this.f5695d;
        if (!Float.isNaN(f11) && f7 > f11) {
            return false;
        }
        return true;
    }
}
