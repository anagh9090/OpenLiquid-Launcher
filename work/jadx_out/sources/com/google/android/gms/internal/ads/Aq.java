package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Aq {

    /* renamed from: a, reason: collision with root package name */
    public final int f7241a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7242b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7243c;

    public Aq(int i6, int i7, boolean z5) {
        this.f7241a = i6;
        this.f7242b = i7;
        this.f7243c = z5;
    }

    public static ArrayList a(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            int i6 = 0;
            int i7 = 0;
            boolean z5 = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if ("width".equals(nextName)) {
                    i6 = jsonReader.nextInt();
                } else if ("height".equals(nextName)) {
                    i7 = jsonReader.nextInt();
                } else if ("is_fluid_height".equals(nextName)) {
                    z5 = jsonReader.nextBoolean();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            arrayList.add(new Aq(i6, i7, z5));
        }
        jsonReader.endArray();
        return arrayList;
    }
}
