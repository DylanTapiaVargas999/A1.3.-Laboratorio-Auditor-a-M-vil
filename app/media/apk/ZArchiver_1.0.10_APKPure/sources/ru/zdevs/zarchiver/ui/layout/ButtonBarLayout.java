package ru.zdevs.zarchiver.ui.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1772a;

    /* renamed from: b  reason: collision with root package name */
    public int f1773b;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1772a = true;
        this.f1773b = -1;
    }

    private void setStacked(boolean z2) {
        int i2;
        int i3;
        setOrientation(z2 ? 1 : 0);
        if (z2) {
            i2 = 8388613;
        } else {
            i2 = 80;
        }
        setGravity(i2);
        View findViewById = findViewById(R.id.spacer);
        if (findViewById != null) {
            if (z2) {
                i3 = 8;
            } else {
                i3 = 4;
            }
            findViewById.setVisibility(i3);
        }
        for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
            bringChildToFront(getChildAt(childCount));
        }
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        int size = View.MeasureSpec.getSize(i2);
        int i6 = 0;
        if (this.f1772a) {
            if (size > this.f1773b) {
                if (getOrientation() == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    setStacked(false);
                }
            }
            this.f1773b = size;
        }
        if (getOrientation() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && View.MeasureSpec.getMode(i2) == 1073741824) {
            i4 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z3 = true;
        } else {
            i4 = i2;
            z3 = false;
        }
        super.onMeasure(i4, i3);
        if (this.f1772a) {
            if (getOrientation() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4 && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
                setStacked(true);
                z3 = true;
            }
        }
        if (z3) {
            super.onMeasure(i2, i3);
        }
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            i5 = -1;
            if (i7 < childCount) {
                if (getChildAt(i7).getVisibility() == 0) {
                    break;
                }
                i7++;
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 >= 0) {
            View childAt = getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin + 0;
            if (getOrientation() == 1) {
                i6 = 1;
            }
            if (i6 != 0) {
                int i8 = i7 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i8 >= childCount2) {
                        break;
                    } else if (getChildAt(i8).getVisibility() == 0) {
                        i5 = i8;
                        break;
                    } else {
                        i8++;
                    }
                }
                if (i5 >= 0) {
                    i6 = (int) ((getResources().getDisplayMetrics().density * 16.0f) + getChildAt(i5).getPaddingTop() + measuredHeight);
                } else {
                    i6 = measuredHeight;
                }
            } else {
                i6 = getPaddingBottom() + measuredHeight;
            }
        }
        if (getMinimumHeight() != i6) {
            setMinimumHeight(i6);
        }
    }

    public void setAllowStacking(boolean z2) {
        if (this.f1772a != z2) {
            this.f1772a = z2;
            if (!z2 && getOrientation() == 1) {
                setStacked(false);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        super.setMinimumHeight(i2);
    }
}
