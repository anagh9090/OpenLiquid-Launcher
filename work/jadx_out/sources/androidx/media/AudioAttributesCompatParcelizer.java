package androidx.media;

/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(D0.a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        D0.c cVar = audioAttributesCompat.f6313a;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        audioAttributesCompat.f6313a = (AudioAttributesImpl) cVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, D0.a aVar) {
        aVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f6313a;
        aVar.i(1);
        aVar.k(audioAttributesImpl);
    }
}
