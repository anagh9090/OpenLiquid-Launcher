package androidx.media;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(D0.a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f6316a = aVar.f(audioAttributesImplBase.f6316a, 1);
        audioAttributesImplBase.f6317b = aVar.f(audioAttributesImplBase.f6317b, 2);
        audioAttributesImplBase.f6318c = aVar.f(audioAttributesImplBase.f6318c, 3);
        audioAttributesImplBase.f6319d = aVar.f(audioAttributesImplBase.f6319d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, D0.a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f6316a, 1);
        aVar.j(audioAttributesImplBase.f6317b, 2);
        aVar.j(audioAttributesImplBase.f6318c, 3);
        aVar.j(audioAttributesImplBase.f6319d, 4);
    }
}
