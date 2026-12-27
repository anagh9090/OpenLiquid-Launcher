package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashMap;
import w.C2173a;

/* loaded from: classes.dex */
public class Barrier extends b {

    /* renamed from: r, reason: collision with root package name */
    public int f5599r;

    /* renamed from: s, reason: collision with root package name */
    public int f5600s;

    /* renamed from: t, reason: collision with root package name */
    public C2173a f5601t;

    public Barrier(Context context) {
        super(context);
        this.f5609k = new int[32];
        this.f5615q = new HashMap();
        this.f5611m = context;
        g(null);
        super.setVisibility(8);
    }

    public final void g(AttributeSet attributeSet) {
        int[] iArr = t.f5821b;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, iArr);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f5613o = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f5614p = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f5601t = new C2173a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, iArr);
            int indexCount2 = obtainStyledAttributes2.getIndexCount();
            for (int i7 = 0; i7 < indexCount2; i7++) {
                int index2 = obtainStyledAttributes2.getIndex(i7);
                if (index2 == 26) {
                    setType(obtainStyledAttributes2.getInt(index2, 0));
                } else if (index2 == 25) {
                    this.f5601t.f24402w0 = obtainStyledAttributes2.getBoolean(index2, true);
                } else if (index2 == 27) {
                    this.f5601t.f24403x0 = obtainStyledAttributes2.getDimensionPixelSize(index2, 0);
                }
            }
            obtainStyledAttributes2.recycle();
        }
        this.f5612n = this.f5601t;
        f();
    }

    public boolean getAllowsGoneWidget() {
        return this.f5601t.f24402w0;
    }

    public int getMargin() {
        return this.f5601t.f24403x0;
    }

    public int getType() {
        return this.f5599r;
    }

    public final void h(w.e eVar, int i6, boolean z5) {
        this.f5600s = i6;
        if (z5) {
            int i7 = this.f5599r;
            if (i7 == 5) {
                this.f5600s = 1;
            } else if (i7 == 6) {
                this.f5600s = 0;
            }
        } else {
            int i8 = this.f5599r;
            if (i8 == 5) {
                this.f5600s = 0;
            } else if (i8 == 6) {
                this.f5600s = 1;
            }
        }
        if (eVar instanceof C2173a) {
            ((C2173a) eVar).f24401v0 = this.f5600s;
        }
    }

    public void setAllowsGoneWidget(boolean z5) {
        this.f5601t.f24402w0 = z5;
    }

    public void setDpMargin(int i6) {
        this.f5601t.f24403x0 = (int) ((i6 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i6) {
        this.f5601t.f24403x0 = i6;
    }

    public void setType(int i6) {
        this.f5599r = i6;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5609k = new int[32];
        this.f5615q = new HashMap();
        this.f5611m = context;
        g(attributeSet);
        super.setVisibility(8);
    }
}
