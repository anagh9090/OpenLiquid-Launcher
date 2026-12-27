package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioProfile;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class SD {
    public static UD a(AudioManager audioManager, C0946mB c0946mB) {
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        directProfilesForAttributes = audioManager.getDirectProfilesForAttributes((AudioAttributes) c0946mB.a().f7545l);
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(At.O(12)));
        int i6 = 0;
        for (int i7 = 0; i7 < directProfilesForAttributes.size(); i7++) {
            AudioProfile f6 = LD.f(directProfilesForAttributes.get(i7));
            encapsulationType = f6.getEncapsulationType();
            if (encapsulationType != 1) {
                format = f6.getFormat();
                if (AbstractC1230sp.d(format) || UD.e.containsKey(Integer.valueOf(format))) {
                    Integer valueOf = Integer.valueOf(format);
                    if (!hashMap.containsKey(valueOf)) {
                        channelMasks = f6.getChannelMasks();
                        hashMap.put(valueOf, new HashSet(At.O(channelMasks)));
                    } else {
                        Set set = (Set) hashMap.get(valueOf);
                        set.getClass();
                        channelMasks2 = f6.getChannelMasks();
                        set.addAll(At.O(channelMasks2));
                    }
                }
            }
        }
        Object[] objArr = new Object[4];
        for (Map.Entry entry : hashMap.entrySet()) {
            TD td = new TD(((Integer) entry.getKey()).intValue(), (Set) entry.getValue());
            int i8 = i6 + 1;
            int length = objArr.length;
            if (length < i8) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i8));
            }
            objArr[i6] = td;
            i6 = i8;
        }
        return new UD(AbstractC1191ru.l(i6, objArr));
    }

    public static YD b(AudioManager audioManager, C0946mB c0946mB) {
        List audioDevicesForAttributes;
        if (audioManager != null) {
            audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((AudioAttributes) c0946mB.a().f7545l);
            if (!audioDevicesForAttributes.isEmpty()) {
                return new YD(AbstractC1186rp.h(audioDevicesForAttributes.get(0)));
            }
            return null;
        }
        throw null;
    }
}
