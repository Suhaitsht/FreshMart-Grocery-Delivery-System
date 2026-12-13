
package decorator;

import model.K2636164_BillBreakdown;

public abstract class K2636164_BillDecorator
        implements K2636164_BillComponent {

    // ==============================
    // Attribute
    // ==============================

    protected final K2636164_BillComponent component;

    // ==============================
    // Constructor
    // ==============================

    protected K2636164_BillDecorator(
            K2636164_BillComponent component) {

        if (component == null) {

            throw new IllegalArgumentException(
                    "Bill component is required.");
        }

        this.component = component;
    }

    // ==============================
    // Abstract Billing Method
    // ==============================

    @Override
    public abstract K2636164_BillBreakdown calculate();

}
