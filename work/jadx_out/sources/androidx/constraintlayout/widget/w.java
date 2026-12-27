package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final float f5846a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5847b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5848c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5849d;
    public final int e;

    public w(Context context, XmlResourceParser xmlResourceParser) {
        this.f5846a = Float.NaN;
        this.f5847b = Float.NaN;
        this.f5848c = Float.NaN;
        this.f5849d = Float.NaN;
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
                "layout".equals(resourceTypeName);
            } else if (index == 1) {
                this.f5849d = obtainStyledAttributes.getDimension(index, this.f5849d);
            } else if (index == 2) {
                this.f5847b = obtainStyledAttributes.getDimension(index, this.f5847b);
            } else if (index == 3) {
                this.f5848c = obtainStyledAttributes.getDimension(index, this.f5848c);
            } else if (index == 4) {
                this.f5846a = obtainStyledAttributes.getDimension(index, this.f5846a);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final boolean a(float f6, float f7) {
        float f8 = this.f5846a;
        if (!Float.isNaN(f8) && f6 < f8) {
            return false;
        }
        float f9 = this.f5847b;
        if (!Float.isNaN(f9) && f7 < f9) {
            return false;
        }
        float f10 = this.f5848c;
        if (!Float.isNaN(f10) && f6 > f10) {
            return false;
        }
        float f11 = this.f5849d;
        if (!Float.isNaN(f11) && f7 > f11) {
            return false;
        }
        return true;
    }
}
