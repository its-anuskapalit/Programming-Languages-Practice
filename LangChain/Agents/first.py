from typing import TypedDict, List
from langchain_core.messages import HumanMessage, AIMessage
from langchain_community.chat_models import ChatOllama
from langgraph.graph import StateGraph, START, END

# State
class AgentState(TypedDict):
    message: List

# Local LLM (Ollama)
llm = ChatOllama(model="llama3")

# Node
def process(state: AgentState) -> AgentState:
    response = llm.invoke(state["message"])
    state["message"].append(response)
    return state

# Graph
builder = StateGraph(AgentState)
builder.add_node("process", process)

builder.add_edge(START, "process")
builder.add_edge("process", END)

agent = builder.compile()

# Run
userinput = input("Enter your message: ")

result = agent.invoke({
    "message": [HumanMessage(content=userinput)]
})

print(result["message"][-1].content)