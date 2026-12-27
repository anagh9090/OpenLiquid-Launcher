package com.google.android.gms.internal.ads;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class EA {

    /* renamed from: l, reason: collision with root package name */
    public static final EA f7882l;

    /* renamed from: m, reason: collision with root package name */
    public static final EA f7883m;

    /* renamed from: n, reason: collision with root package name */
    public static final EA[] f7884n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ EA[] f7885o;

    /* renamed from: k, reason: collision with root package name */
    public final int f7886k;

    /* JADX INFO: Fake field, exist only in values array */
    EA EF0;

    static {
        VA va = VA.f10531o;
        EA ea = new EA("DOUBLE", 0, 0, 1, va);
        VA va2 = VA.f10530n;
        EA ea2 = new EA("FLOAT", 1, 1, 1, va2);
        VA va3 = VA.f10529m;
        EA ea3 = new EA("INT64", 2, 2, 1, va3);
        EA ea4 = new EA("UINT64", 3, 3, 1, va3);
        VA va4 = VA.f10528l;
        EA ea5 = new EA("INT32", 4, 4, 1, va4);
        EA ea6 = new EA("FIXED64", 5, 5, 1, va3);
        EA ea7 = new EA("FIXED32", 6, 6, 1, va4);
        VA va5 = VA.f10532p;
        EA ea8 = new EA("BOOL", 7, 7, 1, va5);
        VA va6 = VA.f10533q;
        EA ea9 = new EA("STRING", 8, 8, 1, va6);
        VA va7 = VA.f10536t;
        EA ea10 = new EA("MESSAGE", 9, 9, 1, va7);
        VA va8 = VA.f10534r;
        EA ea11 = new EA("BYTES", 10, 10, 1, va8);
        EA ea12 = new EA("UINT32", 11, 11, 1, va4);
        VA va9 = VA.f10535s;
        EA ea13 = new EA("ENUM", 12, 12, 1, va9);
        EA ea14 = new EA("SFIXED32", 13, 13, 1, va4);
        EA ea15 = new EA("SFIXED64", 14, 14, 1, va3);
        EA ea16 = new EA("SINT32", 15, 15, 1, va4);
        EA ea17 = new EA("SINT64", 16, 16, 1, va3);
        EA ea18 = new EA("GROUP", 17, 17, 1, va7);
        EA ea19 = new EA("DOUBLE_LIST", 18, 18, 2, va);
        EA ea20 = new EA("FLOAT_LIST", 19, 19, 2, va2);
        EA ea21 = new EA("INT64_LIST", 20, 20, 2, va3);
        EA ea22 = new EA("UINT64_LIST", 21, 21, 2, va3);
        EA ea23 = new EA("INT32_LIST", 22, 22, 2, va4);
        EA ea24 = new EA("FIXED64_LIST", 23, 23, 2, va3);
        EA ea25 = new EA("FIXED32_LIST", 24, 24, 2, va4);
        EA ea26 = new EA("BOOL_LIST", 25, 25, 2, va5);
        EA ea27 = new EA("STRING_LIST", 26, 26, 2, va6);
        EA ea28 = new EA("MESSAGE_LIST", 27, 27, 2, va7);
        EA ea29 = new EA("BYTES_LIST", 28, 28, 2, va8);
        EA ea30 = new EA("UINT32_LIST", 29, 29, 2, va4);
        EA ea31 = new EA("ENUM_LIST", 30, 30, 2, va9);
        EA ea32 = new EA("SFIXED32_LIST", 31, 31, 2, va4);
        EA ea33 = new EA("SFIXED64_LIST", 32, 32, 2, va3);
        EA ea34 = new EA("SINT32_LIST", 33, 33, 2, va4);
        EA ea35 = new EA("SINT64_LIST", 34, 34, 2, va3);
        EA ea36 = new EA("DOUBLE_LIST_PACKED", 35, 35, 3, va);
        f7882l = ea36;
        EA ea37 = new EA("FLOAT_LIST_PACKED", 36, 36, 3, va2);
        EA ea38 = new EA("INT64_LIST_PACKED", 37, 37, 3, va3);
        EA ea39 = new EA("UINT64_LIST_PACKED", 38, 38, 3, va3);
        EA ea40 = new EA("INT32_LIST_PACKED", 39, 39, 3, va4);
        EA ea41 = new EA("FIXED64_LIST_PACKED", 40, 40, 3, va3);
        EA ea42 = new EA("FIXED32_LIST_PACKED", 41, 41, 3, va4);
        EA ea43 = new EA("BOOL_LIST_PACKED", 42, 42, 3, va5);
        EA ea44 = new EA("UINT32_LIST_PACKED", 43, 43, 3, va4);
        EA ea45 = new EA("ENUM_LIST_PACKED", 44, 44, 3, va9);
        EA ea46 = new EA("SFIXED32_LIST_PACKED", 45, 45, 3, va4);
        EA ea47 = new EA("SFIXED64_LIST_PACKED", 46, 46, 3, va3);
        EA ea48 = new EA("SINT32_LIST_PACKED", 47, 47, 3, va4);
        EA ea49 = new EA("SINT64_LIST_PACKED", 48, 48, 3, va3);
        f7883m = ea49;
        f7885o = new EA[]{ea, ea2, ea3, ea4, ea5, ea6, ea7, ea8, ea9, ea10, ea11, ea12, ea13, ea14, ea15, ea16, ea17, ea18, ea19, ea20, ea21, ea22, ea23, ea24, ea25, ea26, ea27, ea28, ea29, ea30, ea31, ea32, ea33, ea34, ea35, ea36, ea37, ea38, ea39, ea40, ea41, ea42, ea43, ea44, ea45, ea46, ea47, ea48, ea49, new EA("GROUP_LIST", 49, 49, 2, va7), new EA("MAP", 50, 50, 4, VA.f10527k)};
        EA[] values = values();
        f7884n = new EA[values.length];
        for (EA ea50 : values) {
            f7884n[ea50.f7886k] = ea50;
        }
    }

    public EA(String str, int i6, int i7, int i8, VA va) {
        this.f7886k = i7;
        int i9 = i8 - 1;
        if (i9 != 1) {
            if (i9 == 3) {
                va.getClass();
            }
        } else {
            va.getClass();
        }
        if (i8 == 1) {
            VA va2 = VA.f10527k;
            va.ordinal();
        }
    }

    public static EA[] values() {
        return (EA[]) f7885o.clone();
    }
}
