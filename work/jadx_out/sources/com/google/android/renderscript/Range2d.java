package com.google.android.renderscript;

/* loaded from: classes.dex */
public final class Range2d {
    private final int endX;
    private final int endY;
    private final int startX;
    private final int startY;

    public Range2d(int i6, int i7, int i8, int i9) {
        this.startX = i6;
        this.endX = i7;
        this.startY = i8;
        this.endY = i9;
    }

    public static /* synthetic */ Range2d copy$default(Range2d range2d, int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = range2d.startX;
        }
        if ((i10 & 2) != 0) {
            i7 = range2d.endX;
        }
        if ((i10 & 4) != 0) {
            i8 = range2d.startY;
        }
        if ((i10 & 8) != 0) {
            i9 = range2d.endY;
        }
        return range2d.copy(i6, i7, i8, i9);
    }

    public final int component1() {
        return this.startX;
    }

    public final int component2() {
        return this.endX;
    }

    public final int component3() {
        return this.startY;
    }

    public final int component4() {
        return this.endY;
    }

    public final Range2d copy(int i6, int i7, int i8, int i9) {
        return new Range2d(i6, i7, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Range2d)) {
            return false;
        }
        Range2d range2d = (Range2d) obj;
        return this.startX == range2d.startX && this.endX == range2d.endX && this.startY == range2d.startY && this.endY == range2d.endY;
    }

    public final int getEndX() {
        return this.endX;
    }

    public final int getEndY() {
        return this.endY;
    }

    public final int getStartX() {
        return this.startX;
    }

    public final int getStartY() {
        return this.startY;
    }

    public int hashCode() {
        return this.endY + ((this.startY + ((this.endX + (this.startX * 31)) * 31)) * 31);
    }

    public String toString() {
        return "Range2d(startX=" + this.startX + ", endX=" + this.endX + ", startY=" + this.startY + ", endY=" + this.endY + ')';
    }

    public Range2d() {
        this(0, 0, 0, 0);
    }
}
