package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(D0.a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f6314a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f6314a, 1);
        audioAttributesImplApi21.f6315b = aVar.f(audioAttributesImplApi21.f6315b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, D0.a aVar) {
        aVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f6314a;
        aVar.i(1);
        ((D0.b) aVar).e.writeParcelable(audioAttributes, 0);
        aVar.j(audioAttributesImplApi21.f6315b, 2);
    }
}
