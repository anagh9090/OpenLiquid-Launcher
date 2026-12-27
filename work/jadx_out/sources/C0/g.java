package C0;

import android.animation.TypeEvaluator;
import w3.a0;

/* loaded from: classes.dex */
public final class g implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public static final g f677a = new Object();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f6, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f7 = ((intValue >> 24) & 255) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float f8 = ((intValue2 >> 24) & 255) / 255.0f;
        float pow = (float) Math.pow(((intValue >> 16) & 255) / 255.0f, 2.2d);
        float pow2 = (float) Math.pow(((intValue >> 8) & 255) / 255.0f, 2.2d);
        float pow3 = (float) Math.pow((intValue & 255) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(((intValue2 >> 16) & 255) / 255.0f, 2.2d);
        float pow5 = (float) Math.pow(((intValue2 >> 8) & 255) / 255.0f, 2.2d);
        float pow6 = (float) Math.pow((intValue2 & 255) / 255.0f, 2.2d);
        float a6 = a0.a(f8, f7, f6, f7);
        float a7 = a0.a(pow4, pow, f6, pow);
        float a8 = a0.a(pow5, pow2, f6, pow2);
        float a9 = a0.a(pow6, pow3, f6, pow3);
        float pow7 = ((float) Math.pow(a7, 0.45454545454545453d)) * 255.0f;
        float pow8 = ((float) Math.pow(a8, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(a9, 0.45454545454545453d)) * 255.0f) | (Math.round(pow7) << 16) | (Math.round(a6 * 255.0f) << 24) | (Math.round(pow8) << 8));
    }
}
