package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.View;

/* loaded from: classes.dex */
public final class B implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final C f5321k;

    /* renamed from: l, reason: collision with root package name */
    public final int f5322l;

    /* renamed from: m, reason: collision with root package name */
    public final int f5323m;

    public B(Context context, C c6, XmlResourceParser xmlResourceParser) {
        this.f5322l = -1;
        this.f5323m = 17;
        this.f5321k = c6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.t.f5832o);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 1) {
                this.f5322l = obtainStyledAttributes.getResourceId(index, this.f5322l);
            } else if (index == 0) {
                this.f5323m = obtainStyledAttributes.getInt(index, this.f5323m);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.view.View] */
    public final void a(MotionLayout motionLayout, int i6, C c6) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i7 = this.f5322l;
        MotionLayout motionLayout2 = motionLayout;
        if (i7 != -1) {
            motionLayout2 = motionLayout.findViewById(i7);
        }
        if (motionLayout2 != null) {
            int i8 = c6.f5327d;
            int i9 = c6.f5326c;
            if (i8 == -1) {
                motionLayout2.setOnClickListener(this);
                return;
            }
            int i10 = this.f5323m;
            int i11 = i10 & 1;
            boolean z9 = true;
            if (i11 != 0 && i6 == i8) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((i10 & 256) != 0 && i6 == i8) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z10 = z5 | z6;
            if (i11 != 0 && i6 == i8) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z11 = z7 | z10;
            if ((i10 & 16) != 0 && i6 == i9) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z12 = z11 | z8;
            if ((i10 & 4096) == 0 || i6 != i9) {
                z9 = false;
            }
            if (z12 | z9) {
                motionLayout2.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z5;
        C c6 = this.f5321k;
        MotionLayout motionLayout = c6.f5331j.f5340a;
        if (motionLayout.isInteractionEnabled()) {
            if (c6.f5327d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.transitionToState(c6.f5326c);
                    return;
                }
                C c7 = new C(c6.f5331j, c6);
                c7.f5327d = currentState;
                c7.f5326c = c6.f5326c;
                motionLayout.setTransition(c7);
                motionLayout.transitionToEnd();
                return;
            }
            C c8 = c6.f5331j.f5342c;
            int i6 = this.f5323m;
            boolean z6 = false;
            boolean z7 = true;
            if ((i6 & 1) == 0 && (i6 & 256) == 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            if ((i6 & 16) == 0 && (i6 & 4096) == 0) {
                z7 = false;
            }
            if (z5 && z7) {
                if (c8 != c6) {
                    motionLayout.setTransition(c6);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z6 = z5;
                    z7 = false;
                }
            } else {
                z6 = z5;
            }
            if (c6 != c8) {
                int i7 = c6.f5326c;
                int i8 = c6.f5327d;
                if (i8 == -1) {
                    if (motionLayout.mCurrentState == i7) {
                        return;
                    }
                } else {
                    int i9 = motionLayout.mCurrentState;
                    if (i9 != i8 && i9 != i7) {
                        return;
                    }
                }
            }
            if (z6 && (i6 & 1) != 0) {
                motionLayout.setTransition(c6);
                motionLayout.transitionToEnd();
                return;
            }
            if (z7 && (i6 & 16) != 0) {
                motionLayout.setTransition(c6);
                motionLayout.transitionToStart();
            } else if (z6 && (i6 & 256) != 0) {
                motionLayout.setTransition(c6);
                motionLayout.setProgress(1.0f);
            } else if (z7 && (i6 & 4096) != 0) {
                motionLayout.setTransition(c6);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}
