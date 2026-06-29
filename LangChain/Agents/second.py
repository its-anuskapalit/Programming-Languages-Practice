from typing import TypedDict, List
from langchain_core.messages import HumanMessage, AIMessage, BaseMessage
from langchain_community.chat_models import ChatOllama
from langgraph.graph import StateGraph, START, END

# State
class AgentState(TypedDict):
    messages: List[BaseMessage]

# LLM
llm = ChatOllama(model="llama3")   # or "phi"

# Node
def process(state: AgentState) -> AgentState:
    response = llm.invoke(state["messages"])
    state["messages"].append(response)
    return state

# Graph
builder = StateGraph(AgentState)
builder.add_node("process", process)

builder.add_edge(START, "process")
builder.add_edge("process", END)

agent = builder.compile()

# 🔁 Conversation History
conversation_history: List[BaseMessage] = []

user_input = input("Enter: ")

while user_input.lower() != "exit":

    # Add user message
    conversation_history.append(HumanMessage(content=user_input))

    # Run graph
    result = agent.invoke({"messages": conversation_history})

    # Print ONLY last AI response
    print("Bot:", result["messages"][-1].content)

    # Update history (important)
    conversation_history = result["messages"]

    # Next input
    user_input = input("Enter: ")