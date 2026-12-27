package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import com.google.android.gms.internal.ads.C0898l7;

@TargetApi(C0898l7.zzm)
/* loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f6314a;

    /* renamed from: b, reason: collision with root package name */
    public int f6315b = -1;

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f6314a.equals(((AudioAttributesImplApi21) obj).f6314a);
    }

    public final int hashCode() {
        return this.f6314a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f6314a;
    }
}
