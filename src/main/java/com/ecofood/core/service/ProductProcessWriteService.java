package com.ecofood.core.service;

import com.ecofood.core.dto.ProductFamilySaveRequest;
import com.ecofood.core.dto.ProductProcessResponse;
import java.util.Collection;
import java.util.Map;

/**
 * Writes/reads a version-1 product process + its 3 attributes for a family
 * id that has no real Product document behind it — today, a Proposition's
 * Plan, which clones a Product's shape (name/description/category/image/
 * ingredients/recipe/costing) but keeps its own identity embedded in its
 * Proposition rather than as a row in the `product` collection. Reuses the
 * exact same `product_process`/attribute collections and CAS-safe write
 * path a real Product uses.
 */
public interface ProductProcessWriteService {
    ProductProcessResponse save(String familyId, ProductFamilySaveRequest request);

    ProductProcessResponse get(String familyId);

    /**
     * Same resolution as {@link #get}, batched for multiple family ids —
     * missing/invalid ids are simply absent from the result rather than
     * throwing, so a caller resolving many ids at once (e.g. a directory
     * page's Plans) can batch the lookup instead of calling get() per id.
     */
    Map<String, ProductProcessResponse> getAll(Collection<String> familyIds);
}
