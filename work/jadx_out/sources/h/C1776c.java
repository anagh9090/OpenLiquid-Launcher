package h;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;
import i.AbstractC1817a;

/* renamed from: h.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1776c extends e2.e {

    /* renamed from: i, reason: collision with root package name */
    public final ObjectAnimator f21563i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f21564j;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.animation.TimeInterpolator, java.lang.Object, h.d] */
    public C1776c(AnimationDrawable animationDrawable, boolean z5, boolean z6) {
        int i6;
        int i7;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        int i8 = z5 ? numberOfFrames - 1 : 0;
        if (z5) {
            i6 = 0;
        } else {
            i6 = numberOfFrames - 1;
        }
        ?? obj = new Object();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        obj.f21566b = numberOfFrames2;
        int[] iArr = obj.f21565a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            obj.f21565a = new int[numberOfFrames2];
        }
        int[] iArr2 = obj.f21565a;
        int i9 = 0;
        for (int i10 = 0; i10 < numberOfFrames2; i10++) {
            if (z5) {
                i7 = (numberOfFrames2 - i10) - 1;
            } else {
                i7 = i10;
            }
            int duration = animationDrawable.getDuration(i7);
            iArr2[i10] = duration;
            i9 += duration;
        }
        obj.f21567c = i9;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i8, i6);
        AbstractC1817a.a(ofInt, true);
        ofInt.setDuration(obj.f21567c);
        ofInt.setInterpolator(obj);
        this.f21564j = z6;
        this.f21563i = ofInt;
    }

    @Override // e2.e
    public final void M() {
        this.f21563i.reverse();
    }

    @Override // e2.e
    public final void N() {
        this.f21563i.start();
    }

    @Override // e2.e
    public final void O() {
        this.f21563i.cancel();
    }

    @Override // e2.e
    public final boolean d() {
        return this.f21564j;
    }
}
