// # License & Terms
//
// This file is part of **Cascara**.
//
// **Cascara** is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program. If not, see <https://www.gnu.org/licenses/>.
//
// ---
//
// ## Special Runtime Exception
//
// As a special exception, the copyright holders of this library give you
// permission to link this library with independent modules to produce an
// executable, regardless of the license terms of these independent modules,
// and to copy and distribute the resulting executable under terms of your
// choice, provided that you also meet, for each linked independent module,
// the terms and conditions of the license of that module.
//
// An independent module is a module which is not derived from or based on
// this library. If you modify this library, you may extend this exception
// to your version of the library, but you are not obligated to do so. If
// you do not wish to do so, delete this exception statement from your
// version.


package io.github.qishr.cascara.lang.jsonpath.processor;

public class EvaluationContext {
    public final Object root;     // $
    public final Object current;  // @
    public final Object parent;   // optional
    public final Integer index;   // optional
    public final int depth;

    public EvaluationContext(Object root, Object current, Object parent, Integer index, int depth) {
        this.root = root;
        this.current = current;
        this.parent = parent;
        this.index = index;
        this.depth = depth;
    }

    public EvaluationContext withCurrent(Object newCurrent) {
        // When moving to a child, we naturally increase the depth
        return new EvaluationContext(root, newCurrent, current, index, depth + 1);
    }

    public EvaluationContext withIndex(int idx) {
        return new EvaluationContext(root, current, parent, idx, depth);
    }

    public int getDepth() { return depth; }
}
