# Document publisher

Document publishing system implemented using the state pattern.

## Class diagram

![Class daigram](class-diagram.png)

## State transition diagram

![State transition diagram](state-diagram.png)

## Explanation

The `Document` class holds its state, ie it is bound to a concrete implementation of `DocumentState`, which is initialized to `DraftState` for a new document. It exposes the same public interface as the state classes and delegates the work directly to the currently set state class instance.

The state class instances also hold a reference to the `Document` that they are bound to. This is required to comply with the given public interface, which does not include the `Document` instance to be modified as a parameter to the methods. In other words, a specific instance of a concrete state works on one specific document. 

Each concrete implementation of `DocumentState` is also bound to one specific `DocumentStatus` enum value.

To change the state of the document, the states themselves can modify the document's state to be a new instance of another state. For example, the `submit` method in `DraftState` sets the document state to be a newly created instance of the `InReviewState`.

If an invalid operation is called (eg. the `edit` method on a document that is already published), the state class throws an `IllegalStateException`. Nothing about the document (including state) is changed in those cases.
